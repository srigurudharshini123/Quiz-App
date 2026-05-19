package QuizApp;
import java.io.*;
import java.util.Scanner;

class Entry{
	String full_path;
	String user;
	boolean login(String user,String pass) {
		this.user=user;
		File folder = new File("C:\\Users\\ELCOT\\OneDrive\\Documents\\miniproject\\");
		File [] files=  folder.listFiles();
		for(File f: files) {
			 String name=f.getName();
			 if(name.endsWith(".txt")) {
				 name=name.replace(".txt", "");
				 String [] parts=name.split("_");
				  if(parts.length==2) {
					  if(user.equalsIgnoreCase(parts[0]) && pass.equals(parts[1])){
						  return true;
					  }
				  }
			 }
		}
		   return false;
		}
	void signup(String name,String email,String password,int age) throws IOException {
		String folderpath= "C:\\Users\\ELCOT\\OneDrive\\Documents\\miniproject\\";
		String filename=name+"_"+password+".txt";
		String fullpath=folderpath+filename;
			BufferedWriter bw=new BufferedWriter(new FileWriter(fullpath));
			bw.write("Name: "+name);
			bw.newLine();
			bw.write("Email: "+email);
			bw.newLine();
			bw.write("Age: "+age);
			bw.newLine();
			bw.write("PassWord: "+password);
			bw.close();
			System.out.println("Account created Successfully...👍");
	}
	}
//for choose files for java topics for quiz
 class QuizCategories extends Entry{
	 String folder;
	 int mark;
	 Scanner s=new Scanner(System.in);
	 void java_options() throws IOException {
		 BufferedReader br=new BufferedReader(new FileReader("C:\\Users\\ELCOT\\OneDrive\\Documents\\miniproject\\options.txt\\"));
		 String line;
		 while((line=br.readLine())!=null) {
			 System.out.println(line);
		 }
	 }
	//java architecture topic
	 void topic_1(String folder) throws IOException{
		 this.folder=folder;
		 int score=0;
		 String folderpath="C:\\Users\\ELCOT\\OneDrive\\Documents\\miniproject\\questions\\";
		 for(int i=1;i<=10;i++) {
			 String fileName=folderpath+folder+"\\q"+i+".txt";
			 BufferedReader br=new BufferedReader(new FileReader(fileName));
			 String line;
			 String correctanswer="";
			 String prevline="";
			 System.out.println("\n--- Question "+i+" ---");
			 while((line=br.readLine())!= null){				
				 if(!prevline.equals("")) {
					 System.out.println(prevline);
				 }
				 prevline=line;
				 }
				 correctanswer=prevline;
			 System.out.print("Enter your Answer: ");
			 String userans =s.next();
		 
			 if(userans.charAt(0)==correctanswer.charAt(0)) {
				 score++;
			 }
		 } 
		 mark=score;
		 System.out.println("\n======== QUIZ COMPLETED ========");
		 System.out.println("Your score: "+score+"/10");
	 if(score>=9 && score<=10) {
		 System.out.println("Outsanding! you have a Amazing Knowledge!🌟");
	 }
	 else if(score>=7) {
		 System.out.println("Almost perfect! Keep Learn👍");
	 }
	 else if(score>=5) {
		 System.out.println("Good effort! You can do even better📝");
	 }
	 else if(score>=3) {
		 System.out.println("Fair attempt! More Practice Needed⚠️");
	 }
	 else if(score>=0) {
		 System.out.println("✖️ Needs Improvement! Don't give up"); 
	 }
	 else {
		 System.out.println("Error for calculating score");
	 }
	 }
	 
 }

public class QuizMy{
	public static void main(String[] args) throws IOException {
	Scanner sc=new Scanner(System.in);	
	QuizCategories su= new QuizCategories();
	 System.out.println("===== WELCOME TO ONLINE QUIZ HUB APP=====");
	 System.out.println("\nChoices...\n 1:  Login \n 2: SignUp");
	 boolean check=true;
	 while(check) {
	 System.out.print("Enter your Choice: ");
	 int a=sc.nextInt();
	 sc.nextLine();
	 switch(a) {
	 case 1:
		System.out.print("Enter your name: ");
		String user=sc.nextLine(); 
		System.out.print("Enter password: ");
		String pass=sc.nextLine();
		boolean login=su.login(user, pass);
		if(login) {
			System.out.println("Login Successful...");
			check=false;
		}
		else {
			System.out.println("You are new use please select signUp option");
		}
	    break;
	 case 2: 
		 System.out.print("Enter name: ");
		 String name=sc.nextLine();
		 System.out.print("Enter email:");
		 String email=sc.nextLine();
		 System.out.print("Creat a new password: ");
		 String password=sc.nextLine();
		 System.out.print("Enter Age: ");
		 int age=sc.nextInt();
		 su.signup(name, email, password, age);
	     check=false;
		 break;
	 }
	}
	  su.java_options();
	 boolean Quiz=true;
	 while(Quiz) {
	 System.out.print("\n===== Enter topic number for Quiz ======\n");
	 int topic=sc.nextInt();
	 if(topic==1) {
		 String topic1="javaArchitecture";
		 su.topic_1(topic1);
	 }
	 else if(topic==2) {
		 String topic1="Datatypes_Type Casting";
		 su.topic_1(topic1);
	 }
	 else if(topic==3) {
		 String topic1="Operators _precedence";
		 su.topic_1(topic1);
	 }
	 else if(topic==4) {
		 String topic1="control_flow_statements";
		 su.topic_1(topic1);
	 }
	 else if(topic==5) {
		 String topic1="Strings";
		 su.topic_1(topic1);
	 }
	 else if(topic==6) {
		 String topic1="Classes_Object";
		 su.topic_1(topic1);
	 }
	 else if(topic==7) {
		 String topic1="Constructors";
		 su.topic_1(topic1);
	 }
	 else if(topic==8) {
		 String topic1="Inheritance_polymorphism";
		 su.topic_1(topic1);
	 }
	 else if(topic==9) {
		 String topic1="Abstraction_Interface";
		 su.topic_1(topic1);
	 }
	 else if(topic==10) {
		 String topic1="Encapsulation_Access Modifiers";
		 su.topic_1(topic1);
	 }
	 else if(topic==11) {
		 String topic1="Exception_Handling";
		 su.topic_1(topic1);
	 }
	 else if(topic==12) {
		 String topic1="Java_collections_framework";
		 su.topic_1(topic1);
	 }
	 else if(topic==13) {
		 String topic1="Multithreading_concurrency";
		 su.topic_1(topic1);
	 }
	 else if(topic==14) {
		 String topic1="Memory_management";
		 su.topic_1(topic1);
	 }
	 else if(topic==15) {
		 String topic1="JDBC_Database_Connectivity";
		 su.topic_1(topic1);
	 }
	 else {
		 System.out.println("please enter the choice between 1 to 15");
	 }
	 System.out.println("\nIf your want to continue enter --> continue");
	 System.out.println("\nOtherwise enter --> stop");
	 String loop=sc.next();
	 if(loop.equalsIgnoreCase("continue")) {
		 Quiz=true;
	 }
	 else{
		 Quiz=false;
	 }
	 
	 }
	}
}


