package Actions;

import Application.CEmbeddedFile;
import Params.CParamExpression;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes10.dex */
public class ACT_RELEASEBINFILE extends CAct {
    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        String path = rhPtr.get_EventExpressionString((CParamExpression) this.evtParams[0]);
        CEmbeddedFile file = rhPtr.rhApp.getEmbeddedFile(path);
        if (file == null) {
            return;
        }
        file.deleteExtracted();
    }
}
