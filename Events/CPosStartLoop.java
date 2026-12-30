package Events;

import Params.CParamExpression;

/* JADX INFO: loaded from: classes8.dex */
public class CPosStartLoop {
    public CParamExpression m_expPtr;
    public String m_name;

    public CPosStartLoop() {
    }

    public CPosStartLoop(String name, CParamExpression expPtr) {
        this.m_name = name;
        this.m_expPtr = expPtr;
    }
}
