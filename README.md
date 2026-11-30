# 1D Elastic Collision Simulator

A one-dimensional perfectly elastic collision simulator built in **Java** and **JavaFX**. The application computes object trajectories over time, detects collisions based on object positions and widths, calculates post-collision velocities, and animates the motion on an automatically scaled horizontal track.

## Demo

https://github.com/user-attachments/assets/634b8bdc-beaf-42df-87e7-6fd390cd16e2

## Features

- **Interactive JavaFX GUI:** Configure mass, initial position, initial velocity, and width for both objects, plus total simulation duration.
- **Input Validation:** Verifies finite numeric inputs, positive mass/width/duration values, and valid starting positions (Object 1 must start to the left of Object 2).
- **Dynamic Track Scaling:** Automatically scales the horizontal track and object widths to fit the entire computed trajectory within the window.
- **Playback Controls:** Includes **Start**, **Pause / Resume**, and **Reset** controls driven by a JavaFX `AnimationTimer`.
- **Live Telemetry:** Displays real-time simulation time, positions, velocities, and collision status (`DETECTED` / `NO COLLISION`).
- **Console Conservation Verification:** Includes a console test runner (`Main.java`) that verifies conservation of linear momentum and kinetic energy across four predefined scenarios.

## Physics & Mathematical Principles

The simulator models two objects moving along a single axis ($x$) without friction or external forces.

### Linear Motion
Between collisions, each object moves at a constant velocity:

$$x(t) = x_0 + v \cdot t$$

### Collision Detection
Object 1 (left) and Object 2 (right) with center positions $x_1, x_2$ and widths $w_1, w_2$ collide when their facing edges meet:

$$x_1(t) + \frac{w_1}{2} \ge x_2(t) - \frac{w_2}{2}$$

### 1D Perfectly Elastic Collision Equations
In a perfectly elastic collision, both **linear momentum** and **kinetic energy** are conserved:

$$m_1 v_1 + m_2 v_2 = m_1 u_1 + m_2 u_2$$

$$\frac{1}{2} m_1 v_1^2 + \frac{1}{2} m_2 v_2^2 = \frac{1}{2} m_1 u_1^2 + \frac{1}{2} m_2 u_2^2$$

Solving these two equations gives the post-collision velocities $u_1$ and $u_2$:

$$u_1 = \frac{m_1 v_1 + m_2 v_2 - m_2(v_1 - v_2)}{m_1 + m_2}$$

$$u_2 = \frac{m_1 v_1 + m_2 v_2 + m_1(v_1 - v_2)}{m_1 + m_2}$$

## Project Architecture

| Class | Responsibility |
| :--- | :--- |
| `PhysicsObject.java` | Data model storing an object's state snapshot (`mass`, `velocity`, `time`, `x`, `initialX`). |
| `CollisionPhysics.java` | Implements linear kinematics, edge-based collision checks, momentum, and 1D elastic collision velocity formulas. |
| `PhysicsEngine.java` | Generates discrete trajectories ($\Delta t = 0.02\text{ s}$), detects collision time, and combines pre- and post-collision trajectories. |
| `GUI.java` | JavaFX application (`950x650`) handling user inputs, validation, animation playback, and live telemetry display. |
| `Main.java` | Console test suite running 4 scenarios and printing initial vs. final momentum and kinetic energy. |

## Technologies Used

- **Java** (JDK 17 / 21)
- **JavaFX** (UI controls, shapes, and `AnimationTimer`)

## Installation & Running

### Prerequisites
- **JDK 17 or higher**
- **JavaFX SDK** matching your JDK version

### Running in Eclipse
1. Clone the repository:
   ```bash
   git clone [https://github.com/apapadakos/1D-Elastic-Collision-Simulator.git](https://github.com/apapadakos/1D-Elastic-Collision-Simulator.git)
