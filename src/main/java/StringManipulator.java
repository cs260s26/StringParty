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

    public void addSteveThoughts(){

        int randNumber=1+(int)(Math.random()*((3-1)+1));
            if(randNumber==1){
          string= string+" Steve liked that message";
        }
        if(randNumber==2){
            string=string+" Steve did not like that message";
        }
        if (randNumber==3){
            string=string+" Oh Steve fell asleep";
        }
    }
}
