package kata.kyu_7;

public class AntiVirusFileScanner {
    public static void main(String[] args) {

    }

    public class AntiVirus {
        private int scanIntensity = 0;

        public void setScanIntensity(int level) {
            scanIntensity = level;
        }

        public String scanFile(File file, VirusDB database) {
            for (int i = scanIntensity; i >= 1; i--) {
                String[] signature = database.getSignatures(i);
                for (String s : signature) {
                    if (file.getData().toLowerCase().contains(s)) {
                        return file.getName() + " is not safe";
                    }
                }
            }
            return file.getName() + " is safe";
        }
    }

    class File {
        private String name;
        private String data;

        public File(String name, String data) {
            this.name = name;
            this.data = data;
        }

        //used in output
        public String getName() {
            return this.name;
        }

        //the String that you need to scan.
        public String getData() {
            return this.data;
        }
    }

    class VirusDB {
        private String[] intensity1Signatures;
        private String[] intensity2Signatures;
        private String[] intensity3Signatures;

        public VirusDB(String[] intensity1Signatures, String[] intensity2Signatures, String[] intensity3Signatures) {
            this.intensity1Signatures = intensity1Signatures;
            this.intensity2Signatures = intensity2Signatures;
            this.intensity3Signatures = intensity3Signatures;
        }

        public String[] getSignatures(int arrayNum) {
            switch (arrayNum) {
                case 1:
                    return this.intensity1Signatures;
                case 2:
                    return this.intensity2Signatures;
                case 3:
                    return this.intensity3Signatures;
                default:
                    return new String[0];
            }
        }
    }
}
