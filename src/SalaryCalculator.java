public class SalaryCalculator {
    static class Employee {
        private final long basePay;
        Employee(long basePay) { this.basePay = basePay; }
        long monthlyPay() { return basePay; }
    }

    static class Developer extends Employee {
        private final long projectBonus;
        Developer(long basePay, long projectBonus) {
            super(basePay);
            this.projectBonus = projectBonus;
        }
        @Override
        long monthlyPay() { return super.monthlyPay() + projectBonus; }
    }

    static class SalesExecutive extends Employee {
        private final long commission;
        SalesExecutive(long basePay, long commission) {
            super(basePay);
            this.commission = commission;
        }
        @Override
        long monthlyPay() { return super.monthlyPay() + commission; }
    }

    public static void main(String[] args) {
        System.out.println("Developer pay: Rs. " + new Developer(40000, 5000).monthlyPay());
        System.out.println("Sales pay: Rs. " + new SalesExecutive(30000, 8000).monthlyPay());
    }
}
