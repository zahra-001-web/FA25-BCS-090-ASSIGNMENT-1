public class LabDemo{
public static void main(String args[]){
Date d1 = new Date(9, 3, 2026);
Lab L1=new Lab("CS-1",30,25,d1); 
L1.setLabDate(d1);
Lab L3=new Lab("CS-2",40,32,d1);
System.out.println("Information of Lab 1");
L1.setdepartmentName("Computer Science");
L1.setsectionName("BCS-C");
L3.setdepartmentName("Software Eng");
L3.setsectionName("BSE-C");

Lab L2=new Lab(L1);
System.out.printf("%110s","-".repeat(110));
System.out.println();
System.out.printf(" %-6s  %-10s  %-19s  %-14s %-19s %-20s %8s","ID","Lab Name","department Name","Section Name","Total Computers","Booked Computers","Date");
System.out.println();
System.out.printf("%110s","-".repeat(110));
System.out.println();
System.out.println(L1);  
System.out.println(L2);
System.out.println(L3);


        }








}
