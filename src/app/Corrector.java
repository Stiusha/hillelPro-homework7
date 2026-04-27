package app;

public class Corrector {

    public String handleData(String[] strs) {
        StringBuilder stringBuilder = new StringBuilder();

        for (int i = 0; i < strs.length; i++) {
            String str = strs[i];
            if (str.contains("b")) {
                str = str.replace("b", "o");
            }
            stringBuilder.append(i + 1).append(") ").append(str);
            if (i != strs.length - 1) {
                stringBuilder.append("\n");
            }
        }
        return stringBuilder.toString();
    }
}


