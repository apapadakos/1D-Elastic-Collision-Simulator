
public class PhysicsObject {
	private double mass; 
	private double velocity; 
	private double time;
	private double x ; 
	private double initialX;
	
	public PhysicsObject(double mass, double velocity,double time, double x,double initialX) {
		this.mass = mass;
		this.velocity = velocity;
		this.time = time;
		this.x = x;
		this.initialX = initialX;
	}


	public double getMass() {
		return mass;
	}

	public void setMass(double mass) {
		if(mass > 0) {
			this.mass = mass;
		}
		
	}

	public double getVelocity() {
		return velocity;
	}

	public void setVelocity(double velocity) {
		this.velocity = velocity;
	}

	public double getTime() {
		return time;
	}


	public void setTime(double time) {
		if(time > 0) {
			this.time = time;
		}
		
	}

	public double getX() {
		return x;
	}


	public void setX(double x) {
		this.x = x;
	}


	public double getInitialX() {
		return initialX;
	}


	public void setInitialX(double initialX) {
		this.initialX = initialX;
	}
	
	
	
	
	

	
	
}
