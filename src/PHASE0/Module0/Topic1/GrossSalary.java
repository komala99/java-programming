package PHASE0.Module0.Topic1;

public class GrossSalary {
    public static void main(String[] args){
        //Problem 5: An employee earns ₹25,000 as basic salary. They receive 10% HRA and 5% allowances.
        // Develop the logic to calculate their gross salary.

        //logic
        //we have basic salary ,hra and allowance.
        //the,need to find gross salary
        //HRA = Basic salary × 20 / 100.
        //DA = Basic salary × 10 / 100.
        //Gross salary = Basic salary + HRA + DA.

        double basicSalary=30000;
        double hra= basicSalary* 20.0 /100;
        double allowance=basicSalary*10.0 /100;

        double grossSalary=basicSalary+hra+allowance;
        System.out.println(hra);
        System.out.println(allowance);
        System.out.println(grossSalary);

    }
}
