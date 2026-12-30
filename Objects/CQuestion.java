package Objects;

import Banks.CImageBank;
import OI.CDefTexts;
import OI.CObjectCommon;
import RunLoop.CCreateObjectInfo;
import Runtime.MMFRuntime;
import Sprites.CMask;
import Sprites.CSprite;
import android.app.AlertDialog;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes13.dex */
public class CQuestion extends CObject {
    AlertDialog alertDialog;
    public int rsBoxCx;
    public int rsBoxCy;
    boolean shown;

    @Override // Objects.CObject
    public void init(CObjectCommon ocPtr, CCreateObjectInfo cob) {
        this.shown = false;
    }

    @Override // Objects.CObject
    public void handle() {
        if (this.shown) {
            return;
        }
        this.shown = true;
        final CDefTexts texts = (CDefTexts) this.hoCommon.ocObject;
        AlertDialog.Builder builder = new AlertDialog.Builder(MMFRuntime.inst);
        builder.setTitle(texts.otTexts[0].tsText);
        builder.setCancelable(false);
        CharSequence[] options = new CharSequence[texts.otNumberOfText - 1];
        for (int i = 1; i < texts.otNumberOfText; i++) {
            options[i - 1] = texts.otTexts[i].tsText;
        }
        builder.setSingleChoiceItems(options, -1, new DialogInterface.OnClickListener() { // from class: Objects.CQuestion.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int n) {
                boolean correct = (texts.otTexts[n + 1].tsFlags & 256) != 0;
                CQuestion.this.hoAdRunHeader.rhEvtProg.push_Event(1, -5439484, n + 1, this, (short) 0);
                if (correct) {
                    CQuestion.this.hoAdRunHeader.rhEvtProg.push_Event(1, -5308412, 0, this, (short) 0);
                } else {
                    CQuestion.this.hoAdRunHeader.rhEvtProg.push_Event(1, -5373948, 0, this, (short) 0);
                }
                this.done();
            }
        });
        this.alertDialog = builder.create();
        this.alertDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: Objects.CQuestion.2
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface d) {
                this.done();
            }
        });
        this.alertDialog.show();
        this.hoAdRunHeader.pause();
    }

    public void done() {
        if (this.alertDialog != null) {
            this.alertDialog.dismiss();
            this.alertDialog = null;
        }
        try {
            this.hoAdRunHeader.resume();
            this.hoAdRunHeader.destroy_Add(this.hoNumber);
        } catch (Exception e) {
        }
    }

    @Override // Objects.CObject
    public void draw() {
    }

    @Override // Objects.CObject, Sprites.IDrawable
    public void spriteDraw(CSprite spr, CImageBank bank, int x, int y) {
        draw();
    }

    @Override // Objects.CObject
    public void modif() {
    }

    @Override // Objects.CObject
    public void display() {
    }

    @Override // Objects.CObject
    public void kill(boolean bFast) {
    }

    @Override // Objects.CObject
    public void getZoneInfos() {
    }

    @Override // Objects.CObject
    public CMask getCollisionMask(int flags) {
        return null;
    }

    @Override // Sprites.IDrawable
    public void spriteKill(CSprite spr) {
    }

    @Override // Objects.CObject, Sprites.IDrawable
    public CMask spriteGetMask() {
        return null;
    }
}
