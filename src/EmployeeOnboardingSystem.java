public class EmployeeOnboardingSystem {
    public  void  details () {
        String name = "Karthika G";
        int age = 21;
        String city = "mumbai";
        float joiningPercentage = 89;
        char performanceGrade = 'A';
        final String COMPANY_NAME = "HDFC Life";
        String HRFeedback;
        System.out.println("Welcome to HDFC Life");
        System.out.println("EmpName:" + name +"\n" + "EmpAge:" +age + "\n" +"EmpCity:" +city +"\n" + "JoiningPercentage:" + joiningPercentage +"\n" + "Performance Grade:" + performanceGrade+"\n"+"Company NAme :" + COMPANY_NAME);

       if (joiningPercentage < 60){
           performanceGrade ='D';
       } else if (joiningPercentage <74) {
           performanceGrade ='C';
       } else if (joiningPercentage <90) {
           performanceGrade ='B';
       } else{
           performanceGrade ='A';
       }

       switch(performanceGrade){
           case 'A': System.out.println("HR Feedback: Star Performer");
                    break;
           case 'B' : System.out.println("HR Feedback: Strong start");
               break;
           case 'C': System.out.println("HR Feedback: Satisfactory");
               break;
           case 'D' : System.out.println("HR Feedback: Needs Mentorship");
               break;
       }

        System.out.println("\n --- Prime Employee codes ---");

      for (int num =2; num<=50; num++){
          boolean isprime =true;
          for(int i=2;i<num;i++){
              if(num %i ==0){
                  isprime=false;
                  break;
              }
          }
          if(!isprime){
              continue;
          }
          System.out.print(num + " ");

      }System.out.println();
   int n=3;
        System.out.println("\n --- Badge Pattern ---");
        for (int i=0;i<n;i++){
            for(int j=0 ;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }

        float monthlyCTC = 58000.50f;
        int monthlyCTCInt = (int) monthlyCTC;
        System.out.println("Float monthlyCTC:" + monthlyCTC);
        System.out.println("Int monthlyCTC:" + monthlyCTCInt );
        int annualCTC = monthlyCTCInt* 12;
        annualCTC+= 10000;
        System.out.println("AnnualCTC with Bonus:" + annualCTC);
    }
}
