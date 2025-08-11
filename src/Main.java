class DiscountChecker {
    public boolean isValid(int percentage) {
        return percentage >= 0 && percentage <= 50;
    }
}

class Main {
    public static void main(String[] args) {
        DiscountChecker checker = new DiscountChecker();
        assert !checker.isValid(100): "100% should be invalid";
        assert checker.isValid(30): "30% should be valid";
        assert !checker.isValid(80): "80% should be invalid"; 
        assert checker.isValid(20): "20% should be valid";
        assert !checker.isValid(60): "60% should be invalid";
        System.out.println("✅ All edge values tests succeeeded");
    }
}