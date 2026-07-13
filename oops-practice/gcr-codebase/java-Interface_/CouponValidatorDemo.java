interface CouponValidator {
    boolean validateCoupon(String code);

    static boolean isLengthValid(String code) {
        return code != null && code.length() >= 6;
    }
}

class ShoppingCart implements CouponValidator {
        @Override
        public boolean validateCoupon(String code) {
            return CouponValidator.isLengthValid(code)
                    && code.startsWith("SAVE")
                    && code.chars().anyMatch(Character::isDigit);
        }
    }

public class CouponValidatorDemo {

    public static void main(String[] args) {
        String[] couponCodes = {"SAVE10", "DISC5", "SAVE20", "HELLO", "SAVE99"};
        ShoppingCart shoppingCart = new ShoppingCart();

        for (String couponCode : couponCodes) {
            boolean valid = shoppingCart.validateCoupon(couponCode);
            System.out.println(couponCode + " -> " + (valid ? "valid" : "invalid"));
        }
    }
}