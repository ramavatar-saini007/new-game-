package Banks;

import Services.CFile;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes9.dex */
public class CEffectBank {
    public static final int EFFECT_SHADERBASEINDEX = 4096;
    long effectsBank;
    int[] effectsOffset;
    public CEffect[] effects = null;
    int nEffects = 0;

    public void preLoad(CFile file) {
        this.effectsBank = file.getFilePointer();
        this.nEffects = file.readAInt();
        if (this.nEffects == 0) {
            return;
        }
        this.effects = new CEffect[this.nEffects];
        this.effectsOffset = new int[this.nEffects];
        for (int n = 0; n < this.nEffects; n++) {
            this.effectsOffset[n] = file.readAInt();
        }
        for (int n2 = 0; n2 < this.nEffects; n2++) {
            this.effects[n2] = new CEffect();
        }
        loadEffects(file);
    }

    public boolean isEmpty() {
        return this.nEffects == 0;
    }

    public void loadEffects(CFile file) {
        for (int n = 0; n < this.nEffects; n++) {
            this.effects[n] = new CEffect();
            if (this.effects[n] != null) {
                long offset = this.effectsBank + ((long) this.effectsOffset[n]);
                this.effects[n].handle = n;
                file.seek(offset);
                int nameOffset = file.readAInt();
                int fxDataOffset = file.readAInt();
                int paramOffset = file.readAInt();
                this.effects[n].options = file.readAInt();
                file.readAInt();
                file.setUnicode(false);
                file.seek(((long) nameOffset) + offset);
                this.effects[n].name = file.readAString();
                file.seek(((long) fxDataOffset) + offset);
                String fxData = file.readAString().replace(IOUtils.LINE_SEPARATOR_WINDOWS, IOUtils.LINE_SEPARATOR_UNIX);
                if (!fxData.isEmpty()) {
                    this.effects[n].vertexData = getVertexBlock(fxData);
                    this.effects[n].fragData = getFragmentBlock(fxData);
                }
                if (paramOffset != 0) {
                    file.seek(((long) paramOffset) + offset);
                    long startParams = file.getFilePointer();
                    this.effects[n].nParams = file.readAInt();
                    if (this.effects[n].nParams != 0) {
                        int paramTypeOffset = file.readAInt();
                        int paramNameOffset = file.readAInt();
                        this.effects[n].fillParams(file, startParams, paramNameOffset, paramTypeOffset);
                    }
                }
                file.setUnicode(true);
            }
        }
    }

    public CEffect getEffectFromIndex(int index) {
        if (index >= 0 && index < this.nEffects) {
            return this.effects[index];
        }
        return null;
    }

    public CEffect getEffectByName(String name) {
        for (int n = 0; n < this.nEffects; n++) {
            if (this.effects[n].name.compareTo(name) == 0) {
                return this.effects[n];
            }
        }
        return null;
    }

    public int getUniversalEffectIndex(String effectName) {
        if (effectName == null || effectName.isEmpty()) {
            return 0;
        }
        if (effectName.equalsIgnoreCase("Add")) {
            return 9;
        }
        if (effectName.equalsIgnoreCase("Invert")) {
            return 2;
        }
        if (effectName.equalsIgnoreCase("Sub")) {
            return 11;
        }
        if (effectName.equalsIgnoreCase("Mno") || effectName.equalsIgnoreCase("Mono")) {
            return 10;
        }
        if (effectName.equalsIgnoreCase("Blend")) {
            return 1;
        }
        if (effectName.equalsIgnoreCase("XOR")) {
            return 3;
        }
        if (effectName.equalsIgnoreCase("OR")) {
            return 5;
        }
        if (effectName.equalsIgnoreCase("AND")) {
            return 4;
        }
        for (int n = 0; n < this.nEffects; n++) {
            if (this.effects[n].name.compareTo(effectName) == 0) {
                int effect = n + 4096;
                return effect;
            }
        }
        return 0;
    }

    private String getVertexBlock(String block) {
        int preS = "//@Begin_vertex\n".length();
        if (block.indexOf("//@Begin_vertex") < 0 || block.indexOf("//@End") >= block.length()) {
            return "";
        }
        String s = block.substring(block.indexOf("//@Begin_vertex") + preS, block.indexOf("\n//@End"));
        return s;
    }

    private String getFragmentBlock(String block) {
        int preS = "//@Begin_fragment\n".length();
        if (block.lastIndexOf("//@Begin_fragment") < 0 || block.lastIndexOf("//@End") >= block.length()) {
            return "";
        }
        String s = block.substring(block.lastIndexOf("//@Begin_fragment") + preS, block.lastIndexOf("\n//@End"));
        return s;
    }
}
