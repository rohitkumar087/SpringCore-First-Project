package app.practice;

public class Learn {
	// Primitive type dependency
	private int sid;
	private String sname;
	// Default constructor
	public Learn() {
		super();
	}
	// Public setter and getter
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	// override toString() method
	@Override
	public String toString() {
		return "Learn [sid=" + sid + ", sname=" + sname + "]";
	}
	
	
	
	
}
