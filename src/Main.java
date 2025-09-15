//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        int numToExamine = 87;
        int intModulo;
        intModulo = numToExamine % 2;
        if (intModulo == 0)
        {
        System.out.println ("The number " + numToExamine + " is even");
        }
        else
        {
        System.out.println ("The number " + numToExamine + " is odd");
        }
    }
}