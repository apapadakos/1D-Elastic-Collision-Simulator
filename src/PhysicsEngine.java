import java.util.ArrayList;

public class PhysicsEngine {
	
	private ArrayList<PhysicsObject> positionOfObject1 = new ArrayList<>();
	private ArrayList<PhysicsObject> positionOfObject2 = new ArrayList<>();
	private ArrayList<PhysicsObject> postCollisionPositions1 = new ArrayList<>();
	private ArrayList<PhysicsObject> postCollisionPositions2 = new ArrayList<>();
	private ArrayList<PhysicsObject> fullTrajectory1 = new ArrayList<>();
	private ArrayList<PhysicsObject> fullTrajectory2 = new ArrayList<>();
	
	CollisionPhysics cp = new CollisionPhysics();
		
	public ArrayList<PhysicsObject> updatePositionfObject1(double mass, double velocity,double time, double initialX, double startTime) {
		positionOfObject1.clear();
			double dt = 0.02;
			int steps = (int)((time-startTime) / dt);
			for(int i =0 ; i <steps; i++) {
				double t = startTime + i*dt;
				double x = cp.calculateX(initialX,t-startTime, velocity);
				positionOfObject1.add(new PhysicsObject(mass , velocity , t , x, initialX));
				
			}
			
			double x = cp.calculateX(initialX, time-startTime, velocity);
			positionOfObject1.add(new PhysicsObject(mass, velocity, time, x, initialX));
			return positionOfObject1;
	}
	


public ArrayList<PhysicsObject> updatePositionfObject2(double mass, double velocity,double time, double initialX, double startTime) {
	positionOfObject2.clear();
		double dt = 0.02;
		int steps = (int)((time-startTime) / dt);
		for(int i =0 ; i <steps; i++) {
			double t = startTime + i*dt;
			double x = cp.calculateX(initialX,t-startTime, velocity);
			positionOfObject2.add(new PhysicsObject(mass , velocity , t , x, initialX));
		}
		
		double x = cp.calculateX(initialX, time-startTime, velocity);
		positionOfObject2.add(new PhysicsObject(mass, velocity, time, x, initialX));
		return positionOfObject2;
	}

	public ArrayList<PhysicsObject> appendPostCollisionBoject1(double mass, double velocity,double time, double initialX, double startTime){
		postCollisionPositions1.clear();
		double dt = 0.02;
		int steps = (int) ( (time-startTime)/dt);
		for(int i =1 ; i <steps; i++) {
			double t = startTime + i*dt;
			double x = cp.calculateX(initialX,t-startTime, velocity);
			postCollisionPositions1.add(new PhysicsObject(mass , velocity , t , x, initialX));
		}
		
		double x = cp.calculateX(initialX, time-startTime, velocity);
		postCollisionPositions1.add(new PhysicsObject(mass, velocity, time, x, initialX));
		return postCollisionPositions1;
		
	}	
	
	public ArrayList<PhysicsObject> appendPostCollisionBoject2(double mass, double velocity,double time, double initialX, double startTime){
		postCollisionPositions2.clear();
		double dt = 0.02;
		int steps = (int) ( (time-startTime)/dt);
		for(int i =1 ; i <steps; i++) {
			double t = startTime + i*dt;
			double x = cp.calculateX(initialX,t-startTime, velocity);
			postCollisionPositions2.add(new PhysicsObject(mass , velocity , t , x, initialX));
		}
		
		double x = cp.calculateX(initialX, time-startTime, velocity);
		postCollisionPositions2.add(new PhysicsObject(mass, velocity, time, x, initialX));
		return postCollisionPositions2;
		
	}	

public double getCollisionTime(double x1,double width1, double x2 ,  double width2 , double time, double velocity1 , double velocity2 ) {
	double dt= 0.02;
	for(double t = 0; t <= time; t += dt) { 
		if(cp.checkForCollision(x1, width1, x2, width2, t, velocity1, velocity2) == true) {
			return t;
		}	
	}
	return -1;
}


	public void getPostCollisionTrajectories(double time, double mass1, double mass2 , double x1 , double x2,
			double velocity1, double velocity2,double width1 , double width2,double initialX1 , double initialX2) {
		
			fullTrajectory1.clear();
			fullTrajectory2.clear();
			postCollisionPositions1.clear();
			postCollisionPositions2.clear();
		
		double t = getCollisionTime(x1, width1, x2, width2, time, velocity1, velocity2);
		if(t != -1) {
			double newX1 = cp.calculateCollisionPositionForObject(initialX1, velocity1, t);
			double newX2 = cp.calculateCollisionPositionForObject(initialX2, velocity2, t);
			double u1 = cp.calculateFinalVelocity1(mass1, velocity1, mass2, velocity2);
			double u2 = cp.calculateFinalVelocity2(mass1, velocity1, mass2, velocity2);
			appendPostCollisionBoject1(mass1, u1, time, newX1, t);
			appendPostCollisionBoject2(mass2, u2, time, newX2, t);
			updatePositionfObject1(mass1, velocity1, t, initialX1, 0);
			updatePositionfObject2(mass2, velocity2, t, initialX2, 0);
			fullTrajectory1.clear();
			fullTrajectory2.clear();
			fullTrajectory1.addAll(positionOfObject1);
			fullTrajectory1.addAll(postCollisionPositions1);
			fullTrajectory2.addAll(positionOfObject2);
			fullTrajectory2.addAll(postCollisionPositions2);
			
		}
		else {
			 	updatePositionfObject1(mass1, velocity1, time, initialX1, 0);
			    updatePositionfObject2(mass2, velocity2, time, initialX2, 0);
			    fullTrajectory1.clear();
			    fullTrajectory2.clear();
			    fullTrajectory1.addAll(positionOfObject1);
			    fullTrajectory2.addAll(positionOfObject2);
		}

	}

	public ArrayList<PhysicsObject> getPositionsOfObject1(){
		return positionOfObject1;
	}

	public ArrayList<PhysicsObject> getPositionsOfObject2(){
		return positionOfObject2;
	}
	
	public ArrayList<PhysicsObject> getPositionsOfObject1AfterCollion(){
		return postCollisionPositions1;
	}
	
	public ArrayList<PhysicsObject> getPositionsOfObject2AfterCollion(){
		return postCollisionPositions2;
	}
	
	public ArrayList<PhysicsObject> getFullTrajectory1() {
	    return fullTrajectory1;
	}

	public ArrayList<PhysicsObject> getFullTrajectory2() {
	    return fullTrajectory2;
	}


}

