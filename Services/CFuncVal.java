package Services;

import Runtime.Log;

/* JADX INFO: loaded from: classes7.dex */
public class CFuncVal {
    public double doubleValue;
    public int intValue;

    public int parse(String s) {
        try {
            if (s.length() >= 3) {
                if (s.charAt(0) == '0' && (s.charAt(1) == 'x' || s.charAt(2) == 'X')) {
                    String ss = s.substring(2);
                    this.intValue = Integer.parseInt(ss, 16);
                    return 0;
                }
                if (s.charAt(0) == '0' && (s.charAt(1) == 'b' || s.charAt(2) == 'B')) {
                    String ss2 = s.substring(2);
                    this.intValue = Integer.parseInt(ss2, 2);
                    return 0;
                }
            }
            String[] parts = s.trim().split("[^0-9.-]");
            if (parts.length > 0 && parts[0].length() > 0) {
                if (parts[0].lastIndexOf(".") != -1) {
                    if (parts.length > 1) {
                        this.doubleValue = Double.valueOf(parts[0]).doubleValue() * Math.pow(10.0d, Integer.valueOf(parts[1]).intValue());
                    } else {
                        this.doubleValue = Double.valueOf(parts[0]).doubleValue();
                    }
                    return 1;
                }
                this.intValue = Integer.valueOf(parts[0]).intValue();
                return 0;
            }
            this.intValue = 0;
            return 0;
        } catch (IndexOutOfBoundsException e) {
            Log.Log("Error on input value first char non number ...");
            this.intValue = 0;
            return 0;
        } catch (NumberFormatException e2) {
            Log.Log("Error on input value ...");
            this.intValue = 0;
            return 0;
        }
    }
}
