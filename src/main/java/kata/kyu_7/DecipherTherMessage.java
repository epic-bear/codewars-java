package kata.kyu_7;


public class DecipherTherMessage {
    public static void main(String[] args) {
        System.out.println(decipher("lvahhe bl lh uhkbgz b vtg'm uxebxox maxkx tkx lh ftgr ahnkl exym"));
    }

    public static String decipher(String codedMessage) {
        String abc = "abcdefghijklmnopqrstuvwxyz";
        String[] data = codedMessage.split("");

        for (int i = 0; i < codedMessage.length(); i++) {
            if (abc.contains(data[i].toLowerCase())) {
                data[i] = Character.isLowerCase(data[i].charAt(0)) ? abc.charAt((abc.indexOf(data[i].toLowerCase()) + 7) % 26) + ""
                        : String.valueOf(abc.charAt((abc.indexOf(data[i].toLowerCase()) + 7) % 26)).toUpperCase();
            }
        }
        return String.join("", data);
    }
}
