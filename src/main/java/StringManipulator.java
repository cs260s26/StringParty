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

    public void censoring(){
        String results = "";

        for (int i = 0; i < string.length() ; i++){
            if (i == 0 || i == string.length() - 4 || i == string.length() - 3
                    || i == string.length() - 2 || i == string.length() - 1){
                results += string.charAt(i);
            } else {
                results += "*";
            }
        }
        string = results;
    }
}