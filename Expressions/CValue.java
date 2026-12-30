package Expressions;

/* JADX INFO: loaded from: classes3.dex */
public class CValue {
    public static final byte TYPE_DOUBLE = 1;
    public static final byte TYPE_INT = 0;
    public static final byte TYPE_STRING = 2;
    public double doubleValue;
    public int intValue;
    public String stringValue;
    public byte type;

    public CValue() {
        this.type = (byte) 0;
        this.intValue = 0;
    }

    public CValue(CValue value) {
        switch (value.type) {
            case 0:
                this.intValue = value.intValue;
                break;
            case 1:
                this.doubleValue = value.doubleValue;
                break;
            case 2:
                this.stringValue = new String(value.stringValue);
                break;
        }
        this.type = value.type;
    }

    public CValue(int i) {
        this.type = (byte) 0;
        this.intValue = i;
    }

    public CValue(double d) {
        this.type = (byte) 1;
        this.doubleValue = d;
    }

    public CValue(String s) {
        this.type = (byte) 2;
        this.stringValue = s;
    }

    public byte getType() {
        return this.type;
    }

    public int getInt() {
        switch (this.type) {
            case 0:
                return this.intValue;
            case 1:
                return (int) this.doubleValue;
            default:
                return 0;
        }
    }

    public double getDouble() {
        switch (this.type) {
            case 0:
                return this.intValue;
            case 1:
                return this.doubleValue;
            default:
                return 0.0d;
        }
    }

    public String getString() {
        if (this.type == 2) {
            return this.stringValue;
        }
        return "";
    }

    public void forceInt(int value) {
        this.type = (byte) 0;
        this.intValue = value;
    }

    public void forceDouble(double value) {
        this.type = (byte) 1;
        this.doubleValue = value;
    }

    public void forceString(String value) {
        this.type = (byte) 2;
        this.stringValue = new String(value);
    }

    public void forceStringFromInt(int value) {
        this.type = (byte) 2;
        this.stringValue = Integer.toString(value);
    }

    public void forceStringFromDouble(double value) {
        this.type = (byte) 2;
        if (value - ((double) ((int) value)) != 0.0d) {
            this.stringValue = Double.toString(value);
        } else {
            this.stringValue = Integer.toString((int) value);
        }
    }

    public void forceValue(CValue value) {
        this.type = value.type;
        switch (this.type) {
            case 0:
                this.intValue = value.intValue;
                break;
            case 1:
                this.doubleValue = value.doubleValue;
                break;
            case 2:
                this.stringValue = new String(value.stringValue);
                break;
        }
    }

    public void setValue(CValue value) {
        switch (this.type) {
            case 0:
                this.intValue = value.getInt();
                break;
            case 1:
                this.doubleValue = value.getDouble();
                break;
            case 2:
                this.stringValue = new String(value.stringValue);
                break;
        }
    }

    public void convertToDouble() {
        if (this.type == 0) {
            this.doubleValue = this.intValue;
            this.type = (byte) 1;
        }
    }

    public void convertToInt() {
        if (this.type == 1) {
            this.intValue = (int) this.doubleValue;
            this.type = (byte) 0;
        }
    }

    public void add(CValue value) {
        switch (this.type) {
            case 0:
                if (value.type == 0) {
                    this.intValue += value.intValue;
                } else if (value.type == 1) {
                    this.doubleValue = this.intValue;
                    this.type = (byte) 1;
                    this.doubleValue += value.doubleValue;
                }
                break;
            case 1:
                if (value.type == 1) {
                    this.doubleValue += value.doubleValue;
                } else if (value.type == 0) {
                    this.doubleValue += (double) value.intValue;
                }
                break;
            case 2:
                this.stringValue = new String(this.stringValue + value.stringValue);
                break;
        }
    }

    public void add(int value) {
        switch (this.type) {
            case 0:
                this.intValue += value;
                break;
            case 1:
                this.doubleValue += (double) value;
                break;
        }
    }

    public void add(double value) {
        switch (this.type) {
            case 0:
                this.doubleValue = this.intValue;
                this.type = (byte) 1;
                this.doubleValue += value;
                break;
            case 1:
                this.doubleValue += value;
                break;
        }
    }

    public void sub(CValue value) {
        switch (this.type) {
            case 0:
                if (value.type == 0) {
                    this.intValue -= value.intValue;
                } else if (value.type == 1) {
                    this.doubleValue = this.intValue;
                    this.type = (byte) 1;
                    this.doubleValue -= value.doubleValue;
                }
                break;
            case 1:
                if (value.type == 1) {
                    this.doubleValue -= value.doubleValue;
                } else if (value.type == 0) {
                    this.doubleValue -= (double) value.intValue;
                }
                break;
        }
    }

    public void sub(int value) {
        switch (this.type) {
            case 0:
                this.intValue -= value;
                break;
            case 1:
                this.doubleValue -= (double) value;
                break;
        }
    }

    public void sub(double value) {
        switch (this.type) {
            case 0:
                this.doubleValue = this.intValue;
                this.type = (byte) 1;
                this.doubleValue -= value;
                break;
            case 1:
                this.doubleValue -= value;
                break;
        }
    }

    public void negate() {
        switch (this.type) {
            case 0:
                this.intValue = -this.intValue;
                break;
            case 1:
                this.doubleValue = -this.doubleValue;
                break;
        }
    }

    public void mul(CValue value) {
        switch (this.type) {
            case 0:
                if (value.type == 0) {
                    this.intValue *= value.intValue;
                } else if (value.type == 1) {
                    this.doubleValue = this.intValue;
                    this.type = (byte) 1;
                    this.doubleValue *= value.doubleValue;
                }
                break;
            case 1:
                if (value.type == 1) {
                    this.doubleValue *= value.doubleValue;
                } else if (value.type == 0) {
                    this.doubleValue *= (double) value.intValue;
                }
                break;
        }
    }

    public void div(CValue value) {
        switch (this.type) {
            case 0:
                if (value.type == 0) {
                    if (value.intValue != 0) {
                        this.intValue /= value.intValue;
                    } else {
                        this.intValue = 0;
                    }
                } else if (value.type == 1) {
                    this.doubleValue = this.intValue;
                    this.type = (byte) 1;
                    if (value.doubleValue != 0.0d) {
                        this.doubleValue /= value.doubleValue;
                    } else {
                        this.doubleValue = 0.0d;
                    }
                }
                break;
            case 1:
                if (value.type != 1) {
                    if (value.type == 0) {
                        if (value.intValue != 0) {
                            this.doubleValue /= (double) value.intValue;
                        } else {
                            this.doubleValue = 0.0d;
                        }
                    }
                } else if (value.doubleValue != 0.0d) {
                    this.doubleValue /= value.doubleValue;
                } else {
                    this.doubleValue = 0.0d;
                }
                break;
        }
    }

    public void pow(CValue value) {
        switch (this.type) {
            case 0:
                if (value.type == 0) {
                    this.intValue = (int) Math.pow(this.intValue, value.intValue);
                } else if (value.type == 1) {
                    this.doubleValue = this.intValue;
                    this.type = (byte) 1;
                    this.doubleValue = Math.pow(this.doubleValue, value.doubleValue);
                }
                break;
            case 1:
                if (value.type == 1) {
                    this.doubleValue = Math.pow(this.doubleValue, value.doubleValue);
                } else if (value.type == 0) {
                    this.doubleValue = Math.pow(this.doubleValue, value.intValue);
                }
                break;
        }
    }

    public void mod(CValue value) {
        switch (this.type) {
            case 0:
                if (value.type == 0) {
                    if (value.intValue != 0) {
                        this.intValue %= value.intValue;
                    } else {
                        this.intValue = 0;
                    }
                } else if (value.type == 1) {
                    this.doubleValue = this.intValue;
                    this.type = (byte) 1;
                    if (value.doubleValue != 0.0d) {
                        this.doubleValue %= value.doubleValue;
                    } else {
                        this.doubleValue = 0.0d;
                    }
                }
                break;
            case 1:
                if (value.type != 1) {
                    if (value.type == 0) {
                        if (value.intValue != 0) {
                            this.doubleValue %= (double) value.intValue;
                        } else {
                            this.doubleValue = 0.0d;
                        }
                    }
                } else if (value.doubleValue != 0.0d) {
                    this.doubleValue %= value.doubleValue;
                } else {
                    this.doubleValue = 0.0d;
                }
                break;
        }
    }

    public void andLog(CValue value) {
        switch (this.type) {
            case 0:
                break;
            case 1:
                this.intValue = (int) this.doubleValue;
                this.type = (byte) 0;
                break;
            default:
                return;
        }
        if (value.type == 0) {
            this.intValue &= value.intValue;
        } else if (value.type == 1) {
            this.intValue &= (int) value.doubleValue;
        }
    }

    public void orLog(CValue value) {
        switch (this.type) {
            case 0:
                break;
            case 1:
                this.intValue = (int) this.doubleValue;
                this.type = (byte) 0;
                break;
            default:
                return;
        }
        if (value.type == 0) {
            this.intValue |= value.intValue;
        } else if (value.type == 1) {
            this.intValue |= (int) value.doubleValue;
        }
    }

    public void xorLog(CValue value) {
        switch (this.type) {
            case 0:
                break;
            case 1:
                this.intValue = (int) this.doubleValue;
                this.type = (byte) 0;
                break;
            default:
                return;
        }
        if (value.type == 0) {
            this.intValue ^= value.intValue;
        } else if (value.type == 1) {
            this.intValue ^= (int) value.doubleValue;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public boolean equal(CValue value) {
        switch (this.type) {
            case 0:
                if (value.type == 0) {
                    return this.intValue == value.intValue;
                }
                return value.type == 1 && ((double) this.intValue) == value.doubleValue;
            case 1:
                if (value.type == 1) {
                    return this.doubleValue == value.doubleValue;
                }
                return value.type == 0 && this.doubleValue == ((double) value.intValue);
            case 2:
                if (value.type == 2) {
                    return this.stringValue.equals(value.stringValue);
                }
                return false;
            default:
                return false;
        }
    }

    public boolean equal(int value) {
        switch (this.type) {
            case 0:
                return this.intValue == value;
            case 1:
                return this.doubleValue == ((double) value);
            default:
                return false;
        }
    }

    public boolean equal(double value) {
        switch (this.type) {
            case 0:
                return ((double) this.intValue) == value;
            case 1:
                return this.doubleValue == value;
            default:
                return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public boolean greater(CValue value) {
        switch (this.type) {
            case 0:
                if (value.type == 0) {
                    return this.intValue >= value.intValue;
                }
                return value.type == 1 && ((double) this.intValue) >= value.doubleValue;
            case 1:
                if (value.type == 1) {
                    return this.doubleValue >= value.doubleValue;
                }
                return value.type == 0 && this.doubleValue >= ((double) value.intValue);
            case 2:
                return value.type == 2 && this.stringValue.compareTo(value.stringValue) >= 0;
            default:
                return false;
        }
    }

    public boolean greater(int value) {
        switch (this.type) {
            case 0:
                return this.intValue >= value;
            case 1:
                return this.doubleValue >= ((double) value);
            default:
                return false;
        }
    }

    public boolean greater(double value) {
        switch (this.type) {
            case 0:
                return ((double) this.intValue) >= value;
            case 1:
                return this.doubleValue >= value;
            default:
                return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public boolean lower(CValue value) {
        switch (this.type) {
            case 0:
                if (value.type == 0) {
                    return this.intValue <= value.intValue;
                }
                return value.type == 1 && ((double) this.intValue) <= value.doubleValue;
            case 1:
                if (value.type == 1) {
                    return this.doubleValue <= value.doubleValue;
                }
                return value.type == 0 && this.doubleValue <= ((double) value.intValue);
            case 2:
                return value.type == 2 && this.stringValue.compareTo(value.stringValue) <= 0;
            default:
                return false;
        }
    }

    public boolean lower(int value) {
        switch (this.type) {
            case 0:
                return this.intValue <= value;
            case 1:
                return this.doubleValue <= ((double) value);
            default:
                return false;
        }
    }

    public boolean lower(double value) {
        switch (this.type) {
            case 0:
                return ((double) this.intValue) <= value;
            case 1:
                return this.doubleValue <= value;
            default:
                return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public boolean greaterThan(CValue value) {
        switch (this.type) {
            case 0:
                if (value.type == 0) {
                    return this.intValue > value.intValue;
                }
                return value.type == 1 && ((double) this.intValue) > value.doubleValue;
            case 1:
                if (value.type == 1) {
                    return this.doubleValue > value.doubleValue;
                }
                return value.type == 0 && this.doubleValue > ((double) value.intValue);
            case 2:
                return value.type == 2 && this.stringValue.compareTo(value.stringValue) > 0;
            default:
                return false;
        }
    }

    public boolean greaterThan(int value) {
        switch (this.type) {
            case 0:
                return this.intValue > value;
            case 1:
                return this.doubleValue > ((double) value);
            default:
                return false;
        }
    }

    public boolean greaterThan(double value) {
        switch (this.type) {
            case 0:
                return ((double) this.intValue) > value;
            case 1:
                return this.doubleValue > value;
            default:
                return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public boolean lowerThan(CValue value) {
        switch (this.type) {
            case 0:
                if (value.type == 0) {
                    return this.intValue < value.intValue;
                }
                return value.type == 1 && ((double) this.intValue) < value.doubleValue;
            case 1:
                if (value.type == 1) {
                    return this.doubleValue < value.doubleValue;
                }
                return value.type == 0 && this.doubleValue < ((double) value.intValue);
            case 2:
                return value.type == 2 && this.stringValue.compareTo(value.stringValue) < 0;
            default:
                return false;
        }
    }

    public boolean lowerThan(int value) {
        switch (this.type) {
            case 0:
                return this.intValue < value;
            case 1:
                return this.doubleValue < ((double) value);
            default:
                return false;
        }
    }

    public boolean lowerThan(double value) {
        switch (this.type) {
            case 0:
                return ((double) this.intValue) < value;
            case 1:
                return this.doubleValue < value;
            default:
                return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public boolean notEqual(CValue value) {
        switch (this.type) {
            case 0:
                if (value.type == 0) {
                    return this.intValue != value.intValue;
                }
                return value.type == 1 && ((double) this.intValue) != value.doubleValue;
            case 1:
                if (value.type == 1) {
                    return this.doubleValue != value.doubleValue;
                }
                return value.type == 0 && this.doubleValue != ((double) value.intValue);
            case 2:
                return value.type == 2 && this.stringValue.compareTo(value.stringValue) != 0;
            default:
                return false;
        }
    }

    public boolean notEqual(int value) {
        switch (this.type) {
            case 0:
                return this.intValue != value;
            case 1:
                return this.doubleValue != ((double) value);
            default:
                return false;
        }
    }

    public boolean notEqual(double value) {
        switch (this.type) {
            case 0:
                return ((double) this.intValue) != value;
            case 1:
                return this.doubleValue != value;
            default:
                return false;
        }
    }
}
