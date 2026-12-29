package View;

import Model.Robot;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.Dimension;
import java.awt.Point;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Predicate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Plays the shipped level step by step, with the game clock stopped. */
class GameTest {

    private GamePanel game;

    @BeforeEach
    void startLevel() throws Exception {
        game = new GamePanel(new Dimension(1920, 1080));
        game.controller.stopClock();
    }

    @Test
    void theLevelHasEnemiesAndTheKeyIsNotGiven() {
        assertEquals(3, game.robots.size());
        assertEquals("", game.grandmother.getInventory()[1]);
        assertEquals(100, game.grandmother.getHealthPower());
    }

    @Test
    void everythingNeededToWinCanBeReachedFromTheStart() {
        Set<Point> reachable = walk(new Point(64, 64));
        assertTrue(any(reachable, p -> touches(p, game.weapon.getX(), game.weapon.getY())), "axe");
        assertTrue(any(reachable, p -> touches(p, game.drug.getX(), game.drug.getY())), "banana");
        assertTrue(any(reachable, p -> touches(p, game.key.getX(), game.key.getY())), "key");
        assertTrue(any(reachable, p -> p.x >= game.door.getX() - 10 && p.x <= game.door.getX() + 41
                && p.y >= game.door.getY() - 10 && p.y <= game.door.getY() + 41), "door");
        for (Robot robot : game.robots) {
            assertTrue(reachable.contains(new Point(robot.getPosition_x(), robot.getPosition_y())), "robot");
        }
    }

    @Test
    void everyRobotMakesOneStepPerTick() {
        for (int tick = 0; tick < 200; tick++) {
            var before = game.robots.stream().map(r -> new Point(r.getPosition_x(), r.getPosition_y())).toList();
            game.controller.actionPerformed(null);
            for (int i = 0; i < game.robots.size(); i++) {
                Robot robot = game.robots.get(i);
                assertTrue(before.get(i).distance(robot.getPosition_x(), robot.getPosition_y()) <= 4, "one 4 pixel step");
            }
        }
    }

    @Test
    void robotsNeverWalkThroughWalls() {
        Set<Point> rooms = walk(new Point(64, 64));
        game.grandmother.setHealthPower(Integer.MAX_VALUE);
        for (int tick = 0; tick < 20_000; tick++) {
            game.controller.moveEnemy();
            for (Robot robot : game.robots) {
                Point at = new Point(robot.getPosition_x(), robot.getPosition_y());
                assertTrue(rooms.contains(at), "robot left the rooms at " + at);
            }
        }
    }

    @Test
    void aBlowHitsOnlyTheSideTheHeroFaces() {
        Robot robot = game.robots.getFirst();
        stand(game.grandmother.getPosition_x(), game.grandmother.getPosition_y());
        robot.setPosition_x(game.grandmother.getPosition_x() - 36);
        robot.setPosition_y(game.grandmother.getPosition_y());

        game.grandmother.setHeroWay(2);   // looking right, the robot is on the left
        game.controller.playerInteraction();
        assertEquals(100, robot.getHealthPower());

        game.grandmother.setHeroWay(1);
        game.controller.playerInteraction();
        assertEquals(85, robot.getHealthPower());
    }

    @Test
    void theKeyComesAfterTheLastRobotAndOpensTheDoor() {
        stand(game.key.getX(), game.key.getY());
        game.controller.checkItemPickedUp();
        assertFalse(game.key.isPickedUp(), "robots are still alive");

        game.robots.forEach(robot -> robot.setHealthPower(0));
        game.controller.updating_list_enemy();
        assertTrue(game.robots.isEmpty());
        game.controller.checkItemPickedUp();
        assertEquals("key", game.grandmother.getInventory()[1]);

        game.controller.setItemHold(1);
        stand(game.door.getX(), game.door.getY());
        game.controller.playerInteraction();
        assertTrue(game.controller.isWin_game());
    }

    @Test
    void theAxeAndTheBananaHelpAndNoHealthEndsTheGame() {
        stand(game.weapon.getX(), game.weapon.getY());
        game.controller.checkItemPickedUp();
        assertEquals(40, game.grandmother.getDamage());
        stand(game.drug.getX(), game.drug.getY());
        game.controller.checkItemPickedUp();
        assertEquals(150, game.grandmother.getHealthPower());

        game.grandmother.setHealthPower(0);
        game.controller.actionPerformed(null);
        assertFalse(game.controller.isInGame());
    }

    private void stand(int x, int y) {
        game.grandmother.setPosition_x(x);
        game.grandmother.setPosition_y(y);
    }

    /** All places the hero can get to in 4 pixel steps. */
    private Set<Point> walk(Point start) {
        int[][] steps = {{-4, 0}, {4, 0}, {0, -4}, {0, 4}};
        Set<Point> seen = new HashSet<>(Set.of(start));
        ArrayDeque<Point> queue = new ArrayDeque<>(Set.of(start));
        while (!queue.isEmpty()) {
            Point p = queue.poll();
            for (int way = 0; way < 4; way++) {
                Point next = new Point(p.x + steps[way][0], p.y + steps[way][1]);
                if (game.map.CheckPixelColor(game.image, p.x, p.y, way + 1) && seen.add(next)) {
                    queue.add(next);
                }
            }
        }
        return seen;
    }

    private static boolean any(Set<Point> places, Predicate<Point> test) {
        return places.stream().anyMatch(test);
    }

    private static boolean touches(Point p, int x, int y) {
        return p.x + 15 >= x && p.x + 15 <= x + 31 && p.y + 15 >= y && p.y + 15 <= y + 31;
    }
}
