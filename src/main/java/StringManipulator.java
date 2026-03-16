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

    public void vowelsToUppercase() {string = string.replace("a", "A")
            .replace("e","E").replace("i", "I")
            .replace("o","O").replace("u","U");
    }
}