package variables;

public class InstanceVariable {
	public int rollNum;
	public String name;
	public int totalMarks;
	public int number;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		InstanceVariable in = new InstanceVariable();
		in.rollNum = 100891;
		in.name = "Raghavendra";
		in.totalMarks = 480;
		in.number = 10012;
		
		System.out.println(in.rollNum);
		System.out.println(in.name);
		System.out.println(in.totalMarks);
		System.out.println(in.number);
	}
}
