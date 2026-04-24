package app;

public class Corrector {

    public String handleData(String[] strs) {
        String[] replacedStrs = new String[strs.length];
        for (int i = 0; i < strs.length; i++) {
            String str = strs[i];
            if (str.contains("b")) {
                str = str.replace("b", "o");
            }
            replacedStrs[i] = String.format("%d) %s", i + 1, str);
        }
        return String.join("\n", replacedStrs);
    }
}


