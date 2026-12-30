package Services;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import kotlin.UByte;

/* JADX INFO: compiled from: FontUtils.java */
/* JADX INFO: loaded from: classes7.dex */
class TTFReader {
    private RandomAccessFile m_file = null;

    TTFReader() {
    }

    public String getTTFname(String fontFilename) {
        int version;
        String str;
        int numTables;
        int version2;
        String str2 = null;
        try {
            try {
                this.m_file = new RandomAccessFile(fontFilename, "r");
                int version3 = readDword();
                if (version3 != 1953658213 && version3 != 65536 && version3 != 1330926671) {
                    this.m_file.close();
                    return null;
                }
                int numTables2 = readWord();
                readWord();
                readWord();
                readWord();
                int i = 0;
                while (i < numTables2) {
                    int tag = readDword();
                    readDword();
                    int offset = readDword();
                    int length = readDword();
                    if (tag != 1851878757) {
                        version = version3;
                        str = str2;
                        numTables = numTables2;
                    } else {
                        byte[] table = new byte[length];
                        this.m_file.seek(offset);
                        read(table);
                        int count = getWord(table, 2);
                        int i2 = 4;
                        int string_offset = getWord(table, 4);
                        int record = 0;
                        while (record < count) {
                            int nameid_offset = (record * 12) + 6;
                            int platformID = getWord(table, nameid_offset);
                            String str3 = str2;
                            try {
                                int nameid_value = getWord(table, nameid_offset + 6);
                                if (nameid_value == i2 && platformID == 1) {
                                    int name_length = getWord(table, nameid_offset + 8);
                                    version2 = version3;
                                    int name_offset = getWord(table, nameid_offset + 10) + string_offset;
                                    if (name_offset >= 0) {
                                        int nameid_value2 = name_offset + name_length;
                                        int numTables3 = table.length;
                                        if (nameid_value2 < numTables3) {
                                            this.m_file.close();
                                            return new String(table, name_offset, name_length);
                                        }
                                    }
                                } else {
                                    version2 = version3;
                                }
                                record++;
                                str2 = str3;
                                version3 = version2;
                                numTables2 = numTables2;
                                i2 = 4;
                            } catch (FileNotFoundException e) {
                                return str3;
                            } catch (IOException e2) {
                                return str3;
                            }
                        }
                        version = version3;
                        str = str2;
                        numTables = numTables2;
                    }
                    i++;
                    str2 = str;
                    version3 = version;
                    numTables2 = numTables;
                }
                String str4 = str2;
                this.m_file.close();
                return str4;
            } catch (FileNotFoundException e3) {
                return null;
            } catch (IOException e4) {
                return null;
            }
        } catch (FileNotFoundException e5) {
        } catch (IOException e6) {
        }
    }

    private int readByte() throws IOException {
        return this.m_file.read() & 255;
    }

    private int readWord() throws IOException {
        int b1 = readByte();
        int b2 = readByte();
        return (b1 << 8) | b2;
    }

    private int readDword() throws IOException {
        int b1 = readByte();
        int b2 = readByte();
        int b3 = readByte();
        int b4 = readByte();
        return (b1 << 24) | (b2 << 16) | (b3 << 8) | b4;
    }

    private void read(byte[] array) throws IOException {
        if (this.m_file.read(array) != array.length) {
            throw new IOException();
        }
    }

    private int getWord(byte[] array, int offset) {
        int b1 = array[offset] & UByte.MAX_VALUE;
        int b2 = array[offset + 1] & UByte.MAX_VALUE;
        return (b1 << 8) | b2;
    }

    public void close() throws IOException {
        this.m_file.close();
    }
}
