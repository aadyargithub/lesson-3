import java.util.*;
class grading {
    public static void main(String[] args) {
    int sum=0;
    String result;
     Scanner sc=new Scanner(System.in);
    System.out.println("Enter the number of subjects: ");
    int numberofsubjects=sc.nextInt();
    int marks[]=new int[numberofsubjects];
    System.out.println("Enter the marks for "+numberofsubjects+"subjects. Press enter for anotehr subject: ");
    for (int i=0; i<numberofsubjects; i++){
        marks[i]=sc.nextInt();
    }
    for(int j=0; j<numberofsubjects;j++){
        sum=sum+marks[j];
    }
    int percentage=(sum/numberofsubjects);
    System.out.println("This is the percentage "+percentage+"%");
    if(percentage>95){
        System.out.println("Excellent");
    }
    else if(percentage>50 && percentage<95){
        System.out.println("good");
    }
    else{
        System.out.println("Better luck next time");
    }
    }
}
