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

    public void reverseString() {
        String reversed = "";

        for (int i = string.length() - 1; i >= 0; i--) {
            reversed += string.charAt(i);
        }

        string = reversed;
    }


}