class SandhyaException extends RuntimeException {
    SandhyaException(String message){
        System.out.println(message);
    }
}

class ExceptionDemo{
    public static void main(String[] args) {
        try {
            int[] numbers = {1, 2, 3};
            System.out.println(numbers[5]); // This will throw an ArrayIndexOutOfBoundsException
            int no=10/0;
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new SandhyaException("This is my own exception");
        }catch(ArithmeticException e){
            System.out.println("Caught a Arithmwtic  exception: " + e.getMessage());
        }catch(Exception e){
            System.out.println("Caught a general exception: " + e.getMessage());
        }
         finally {
            System.out.println("This block always executes.");
        }
    }
}