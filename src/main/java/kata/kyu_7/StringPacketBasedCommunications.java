package kata.kyu_7;

public class StringPacketBasedCommunications {
    public static void main(String[] args) {
        System.out.println(communicationModule("H1H10F1200120008F4F4"));
    }

    public static String communicationModule(String packet) {
        String header = packet.substring(0, 4);
        String instruction = packet.substring(4, 8);
        int data1 = Integer.parseInt(packet.substring(8, 12));
        int data2 = Integer.parseInt(packet.substring(12, 16));
        String footer = packet.substring(16, 20);
        
        int result = switch (instruction) {
            case "0F12" -> data1 + data2;
            case "B7A2" -> data1 - data2;
            case "C3D9" -> data1 * data2;
            default -> 0;
        };

        if (result < 0) result = 0;
        if (result > 9999) result = 9999;
        
        String resultStr = String.format("%04d", result);
        return header + "FFFF" + resultStr + "0000" + footer;
    }
}
