
public class CollisionPhysics {
	
	public double calculateX(double intialX , double time , double velocity) {
		double x = 0;
		x = intialX + velocity * time;
		return x;
	}
	
	public double getMomentum(double velocity , double mass) {
		double momentum =0 ;
		momentum = velocity * mass; 
		return momentum;
	}
	
	public boolean checkForCollision(double x1,double width1,  double x2, double width2, double time, double velocity1,double velocity2) {
		
			if(calculateX(x1,time,velocity1)+ width1/2 >= calculateX(x2,time, velocity2)-width2/2) {
				return true;
			}
		return false;
	}
	

	public double calculateFinalVelocity1(double mass1 , double velocity1, double mass2,double velocity2) {
		double finalVelocity1= 0.0;
		finalVelocity1 = ((mass1 * velocity1 ) + (mass2*velocity2) - mass2*(velocity1-velocity2))/(mass1+mass2);
		return finalVelocity1;
	}
	
	public double calculateFinalVelocity2(double mass1 , double velocity1, double mass2,double velocity2) {
		double finalVelocity2= 0.0;
		finalVelocity2 = ((mass1 * velocity1 ) + (mass2*velocity2) + mass1*(velocity1-velocity2))/(mass1+mass2);
		return finalVelocity2;
	}
	
	public double calculateCollisionPositionForObject(double initialX, double velocity, double time) {
		double x = 0;
		x = initialX + velocity*time;
		return x;
	}
	
	public double calculatePositionAfterCollision(double collisionX, double velocity , double time , double collisionTime) {
		double x = 0;
		x = collisionX + velocity * (time - collisionTime);
		return x;
	}
}