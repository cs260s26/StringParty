public class StringManipulator {
    private String string;

    public StringManipulator(String string) {
        this.string = string;
    }

    public String toString() {
        return string;
    }

    public void aToAt() {
        string = string.replaceAll("a", "@");
    }

    public void appendExclaim() {
        string = string + "!!!";
    }

    public void reverseString(){
        String reverse = "";
        char letter;
        for(int i = string.length() - 1; i >= 0; i--){
            letter = string.charAt(i);
            reverse = reverse + letter;
        }
        string = reverse;
    }
}