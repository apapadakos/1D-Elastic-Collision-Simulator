
import javafx.application.Application;
import javafx.animation.AnimationTimer;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class GUI extends Application {

    private static final double TRACK_LEFT = 80;
    private static final double TRACK_RIGHT = 850;
    private static final double TRACK_Y = 280;
    private static final long STEP_NANOS = 20_000_000;

    private PhysicsEngine engine = new PhysicsEngine();

    private AnimationTimer timer;

    private int currentIndex = 0;
    private long lastUpdate = 0;

    private double scale;
    private double minX;

    private double mass1, mass2;
    private double width1, width2;

    private java.util.ArrayList<PhysicsObject> trajectory1;
    private java.util.ArrayList<PhysicsObject> trajectory2;

    private Rectangle object1;
    private Rectangle object2;

    private TextField mass1Input;
    private TextField mass2Input;

    private TextField position1Input;
    private TextField position2Input;

    private TextField velocity1Input;
    private TextField velocity2Input;

    private TextField width1Input;
    private TextField width2Input;

    private TextField durationInput;

    private Label errorLabel;
    private Label timeLabel;
    private Label position1Label;
    private Label position2Label;
    private Label velocity1Label;
    private Label velocity2Label;
    private Label collisionLabel;

    private Button startButton;
    private Button pauseButton;
    private Button resetButton;

    @Override
    public void start(Stage stage) {

        Pane root = new Pane();

        Scene scene = new Scene(root, 950, 650);

        // Title
        Label title = new Label("1D Collision Simulator");
        title.setLayoutX(80);
        title.setLayoutY(25);

        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        // Track
        Line track = new Line(
            TRACK_LEFT,
            TRACK_Y + 25,
            TRACK_RIGHT,
            TRACK_Y + 25
        );

        track.setStroke(Color.GRAY);
        track.setStrokeWidth(3);

        // Objects
        object1 = new Rectangle(60, 45);
        object1.setFill(Color.DODGERBLUE);

        object2 = new Rectangle(60, 45);
        object2.setFill(Color.ORANGERED);

        object1.setLayoutY(TRACK_Y - 20);
        object2.setLayoutY(TRACK_Y - 20);

        // Input labels
        Label mass1Label = new Label("Mass 1 (kg)");
        mass1Label.setLayoutX(80);
        mass1Label.setLayoutY(390);

        Label mass2Label = new Label("Mass 2 (kg)");
        mass2Label.setLayoutX(80);
        mass2Label.setLayoutY(425);

        Label position1LabelInput = new Label("Position 1 (m)");
        position1LabelInput.setLayoutX(300);
        position1LabelInput.setLayoutY(390);

        Label position2LabelInput = new Label("Position 2 (m)");
        position2LabelInput.setLayoutX(300);
        position2LabelInput.setLayoutY(425);

        Label velocity1LabelInput = new Label("Velocity 1 (m/s)");
        velocity1LabelInput.setLayoutX(520);
        velocity1LabelInput.setLayoutY(390);

        Label velocity2LabelInput = new Label("Velocity 2 (m/s)");
        velocity2LabelInput.setLayoutX(520);
        velocity2LabelInput.setLayoutY(425);

        Label width1Label = new Label("Width 1 (m)");
        width1Label.setLayoutX(740);
        width1Label.setLayoutY(390);

        Label width2Label = new Label("Width 2 (m)");
        width2Label.setLayoutX(740);
        width2Label.setLayoutY(425);

        Label durationLabel = new Label("Duration (s)");
        durationLabel.setLayoutX(80);
        durationLabel.setLayoutY(475);

        // Input fields
        mass1Input = new TextField("2");
        mass1Input.setLayoutX(170);
        mass1Input.setLayoutY(385);
        mass1Input.setPrefWidth(80);

        mass2Input = new TextField("4");
        mass2Input.setLayoutX(170);
        mass2Input.setLayoutY(420);
        mass2Input.setPrefWidth(80);

        position1Input = new TextField("0");
        position1Input.setLayoutX(390);
        position1Input.setLayoutY(385);
        position1Input.setPrefWidth(80);

        position2Input = new TextField("15");
        position2Input.setLayoutX(390);
        position2Input.setLayoutY(420);
        position2Input.setPrefWidth(80);

        velocity1Input = new TextField("5");
        velocity1Input.setLayoutX(620);
        velocity1Input.setLayoutY(385);
        velocity1Input.setPrefWidth(80);

        velocity2Input = new TextField("-2");
        velocity2Input.setLayoutX(620);
        velocity2Input.setLayoutY(420);
        velocity2Input.setPrefWidth(80);

        width1Input = new TextField("5");
        width1Input.setLayoutX(820);
        width1Input.setLayoutY(385);
        width1Input.setPrefWidth(80);

        width2Input = new TextField("5");
        width2Input.setLayoutX(820);
        width2Input.setLayoutY(420);
        width2Input.setPrefWidth(80);

        durationInput = new TextField("3");
        durationInput.setLayoutX(170);
        durationInput.setLayoutY(470);
        durationInput.setPrefWidth(80);

        // Buttons
        startButton = new Button("Start");
        startButton.setLayoutX(300);
        startButton.setLayoutY(470);

        pauseButton = new Button("Pause");
        pauseButton.setLayoutX(380);
        pauseButton.setLayoutY(470);
        pauseButton.setDisable(true);

        resetButton = new Button("Reset");
        resetButton.setLayoutX(460);
        resetButton.setLayoutY(470);

        // Information labels
        timeLabel = new Label("Time: 0.00 s");
        timeLabel.setLayoutX(80);
        timeLabel.setLayoutY(530);

        position1Label = new Label("Position 1: -");
        position1Label.setLayoutX(250);
        position1Label.setLayoutY(530);

        position2Label = new Label("Position 2: -");
        position2Label.setLayoutX(420);
        position2Label.setLayoutY(530);

        velocity1Label = new Label("Velocity 1: -");
        velocity1Label.setLayoutX(250);
        velocity1Label.setLayoutY(560);

        velocity2Label = new Label("Velocity 2: -");
        velocity2Label.setLayoutX(420);
        velocity2Label.setLayoutY(560);

        collisionLabel = new Label("Collision: -");
        collisionLabel.setLayoutX(650);
        collisionLabel.setLayoutY(530);

        errorLabel = new Label();
        errorLabel.setTextFill(Color.RED);
        errorLabel.setLayoutX(550);
        errorLabel.setLayoutY(475);

        // Add everything
        root.getChildren().addAll(
            title,
            track,
            object1,
            object2,
            mass1Label,
            mass2Label,
            position1LabelInput,
            position2LabelInput,
            velocity1LabelInput,
            velocity2LabelInput,
            width1Label,
            width2Label,
            durationLabel,
            mass1Input,
            mass2Input,
            position1Input,
            position2Input,
            velocity1Input,
            velocity2Input,
            width1Input,
            width2Input,
            durationInput,
            startButton,
            pauseButton,
            resetButton,
            timeLabel,
            position1Label,
            position2Label,
            velocity1Label,
            velocity2Label,
            collisionLabel,
            errorLabel
        );

        // Animation
        timer = new AnimationTimer() {

            @Override
            public void handle(long now) {

                if (trajectory1 == null) {
                    stop();
                    return;
                }

                if (currentIndex >= trajectory1.size()) {
                    stop();
                    pauseButton.setDisable(true);
                    return;
                }

                if (lastUpdate == 0) {
                    lastUpdate = now;
                }

                while (now - lastUpdate >= STEP_NANOS
                        && currentIndex < trajectory1.size()) {

                    PhysicsObject p1 = trajectory1.get(currentIndex);
                    PhysicsObject p2 = trajectory2.get(currentIndex);

                    double screenX1 =
                        TRACK_LEFT + (p1.getX() - minX) * scale;

                    double screenX2 =
                        TRACK_LEFT + (p2.getX() - minX) * scale;

                    object1.setLayoutX(screenX1 - object1.getWidth() / 2);
                    object2.setLayoutX(screenX2 - object2.getWidth() / 2);

                    timeLabel.setText(
                        String.format("Time: %.2f s", p1.getTime())
                    );

                    position1Label.setText(
                        String.format("Position 1: %.2f m", p1.getX())
                    );

                    position2Label.setText(
                        String.format("Position 2: %.2f m", p2.getX())
                    );

                    velocity1Label.setText(
                        String.format("Velocity 1: %.2f m/s", p1.getVelocity())
                    );

                    velocity2Label.setText(
                        String.format("Velocity 2: %.2f m/s", p2.getVelocity())
                    );

                    currentIndex++;
                    lastUpdate += STEP_NANOS;
                }
            }
        };

        // Start simulation
        startButton.setOnAction(event -> {

            try {

                mass1 = Double.parseDouble(mass1Input.getText());
                mass2 = Double.parseDouble(mass2Input.getText());

                double x1 = Double.parseDouble(position1Input.getText());
                double x2 = Double.parseDouble(position2Input.getText());

                double v1 = Double.parseDouble(velocity1Input.getText());
                double v2 = Double.parseDouble(velocity2Input.getText());

                width1 = Double.parseDouble(width1Input.getText());
                width2 = Double.parseDouble(width2Input.getText());

                double duration = Double.parseDouble(durationInput.getText());

                if (!Double.isFinite(mass1) ||
                    !Double.isFinite(mass2) ||
                    !Double.isFinite(x1) ||
                    !Double.isFinite(x2) ||
                    !Double.isFinite(v1) ||
                    !Double.isFinite(v2) ||
                    !Double.isFinite(width1) ||
                    !Double.isFinite(width2) ||
                    !Double.isFinite(duration)) {

                    errorLabel.setText("Enter finite numbers.");
                    return;
                }

                if (mass1 <= 0 || mass2 <= 0 ||
                    width1 <= 0 || width2 <= 0 || duration <= 0) {

                    errorLabel.setText("Mass, width and duration must be positive.");
                    return;
                }

                if (x1 + width1 / 2 >= x2 - width2 / 2) {
                    errorLabel.setText("Object 1 must start to the left of Object 2.");
                    return;
                }

                errorLabel.setText("");

                timer.stop();

                // Calculate trajectories
                engine.getPostCollisionTrajectories(
                    duration,
                    mass1, mass2,
                    x1, x2,
                    v1, v2,
                    width1, width2,
                    x1, x2
                );

                trajectory1 = engine.getFullTrajectory1();
                trajectory2 = engine.getFullTrajectory2();

                if (trajectory1.isEmpty() || trajectory2.isEmpty() ||
                    trajectory1.size() != trajectory2.size()) {

                    errorLabel.setText("Invalid trajectory.");
                    return;
                }

                // Calculate display scale
                double maxX = Double.NEGATIVE_INFINITY;
                double min = Double.POSITIVE_INFINITY;

                for (int i = 0; i < trajectory1.size(); i++) {

                    double a = trajectory1.get(i).getX();
                    double b = trajectory2.get(i).getX();

                    min = Math.min(min, Math.min(a, b));
                    maxX = Math.max(maxX, Math.max(a, b));
                }

                minX = min - Math.max(width1, width2);
                maxX += Math.max(width1, width2);

                scale = (TRACK_RIGHT - TRACK_LEFT) / (maxX - minX);

                object1.setWidth(width1 * scale);
                object2.setWidth(width2 * scale);

                boolean collision =
                    !engine.getPositionsOfObject1AfterCollion().isEmpty();

                if (collision) {
                    collisionLabel.setText("Collision: DETECTED");
                    collisionLabel.setTextFill(Color.RED);
                } else {
                    collisionLabel.setText("Collision: NO COLLISION");
                    collisionLabel.setTextFill(Color.GREEN);
                }

                currentIndex = 0;
                lastUpdate = 0;

                pauseButton.setText("Pause");
                pauseButton.setDisable(false);

                timer.start();

            } catch (NumberFormatException e) {

                errorLabel.setText("Please enter valid numbers.");

            }
        });

        // Pause / Resume
        pauseButton.setOnAction(event -> {

            if (pauseButton.getText().equals("Pause")) {

                timer.stop();
                pauseButton.setText("Resume");

            } else {

                lastUpdate = 0;
                timer.start();
                pauseButton.setText("Pause");
            }
        });

        // Reset
        resetButton.setOnAction(event -> {

            timer.stop();

            trajectory1 = null;
            trajectory2 = null;

            currentIndex = 0;
            lastUpdate = 0;

            object1.setLayoutX(100);
            object2.setLayoutX(250);

            timeLabel.setText("Time: 0.00 s");

            position1Label.setText("Position 1: -");
            position2Label.setText("Position 2: -");

            velocity1Label.setText("Velocity 1: -");
            velocity2Label.setText("Velocity 2: -");

            collisionLabel.setText("Collision: -");
            errorLabel.setText("");

            pauseButton.setText("Pause");
            pauseButton.setDisable(true);
        });

        stage.setTitle("1D Collision Simulator");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
