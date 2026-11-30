
public class Main {

    public static void main(String[] args) {

        PhysicsEngine engine = new PhysicsEngine();

        // TEST 1: Normal collision
        System.out.println("\n========== TEST 1: NORMAL COLLISION ==========");
        runTest(engine, 2, 4, 0, 15, 5, -2, 5, 5, 3);

        // TEST 2: No collision
        System.out.println("\n========== TEST 2: NO COLLISION ==========");
        runTest(engine, 2, 4, 0, 100, 5, -2, 5, 5, 3);

        // TEST 3: Very different masses
        System.out.println("\n========== TEST 3: DIFFERENT MASSES ==========");
        runTest(engine, 1, 10, 0, 15, 5, -2, 5, 5, 4);

        // TEST 4: Same direction
        System.out.println("\n========== TEST 4: SAME DIRECTION ==========");
        runTest(engine, 2, 3, 0, 15, 5, 2, 5, 5, 4);
    }

    public static void runTest(
            PhysicsEngine engine,
            double m1, double m2,
            double x1, double x2,
            double v1, double v2,
            double w1, double w2,
            double duration) {

        engine.getPostCollisionTrajectories(
                duration,
                m1, m2,
                x1, x2,
                v1, v2,
                w1, w2,
                x1, x2
        );

        var trajectory1 = engine.getFullTrajectory1();
        var trajectory2 = engine.getFullTrajectory2();

        if (trajectory1.isEmpty() || trajectory2.isEmpty()) {
            System.out.println("ERROR: Empty trajectory!");
            return;
        }

        double finalV1 =
                trajectory1.get(trajectory1.size() - 1).getVelocity();

        double finalV2 =
                trajectory2.get(trajectory2.size() - 1).getVelocity();

        double initialMomentum = m1 * v1 + m2 * v2;
        double finalMomentum = m1 * finalV1 + m2 * finalV2;

        double initialEnergy =
                0.5 * m1 * v1 * v1 + 0.5 * m2 * v2 * v2;

        double finalEnergy =
                0.5 * m1 * finalV1 * finalV1
                + 0.5 * m2 * finalV2 * finalV2;

        boolean collision =
                engine.getPositionsOfObject1AfterCollion().size() > 0;

        System.out.println("Collision detected: " + collision);

        System.out.printf("Final velocity 1: %.4f%n", finalV1);
        System.out.printf("Final velocity 2: %.4f%n", finalV2);

        System.out.printf("Initial momentum: %.4f%n", initialMomentum);
        System.out.printf("Final momentum:   %.4f%n", finalMomentum);

        System.out.printf("Initial energy: %.4f J%n", initialEnergy);
        System.out.printf("Final energy:   %.4f J%n", finalEnergy);

        System.out.println("Trajectory 1 points: " + trajectory1.size());
        System.out.println("Trajectory 2 points: " + trajectory2.size());
    }
}
