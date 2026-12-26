package d4;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import m.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f19386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final oc.b f19387b;

    public b(n nVar, InputConnection inputConnection, EditorInfo editorInfo) {
        oc.b bVar = new oc.b(10);
        super(inputConnection, false);
        this.f19386a = nVar;
        this.f19387b = bVar;
        if (b4.j.c()) {
            b4.j.a().h(editorInfo);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i4, int i10) {
        Editable editableText = this.f19386a.getEditableText();
        this.f19387b.getClass();
        return oc.b.l(this, editableText, i4, i10, false) || super.deleteSurroundingText(i4, i10);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i4, int i10) {
        Editable editableText = this.f19386a.getEditableText();
        this.f19387b.getClass();
        return oc.b.l(this, editableText, i4, i10, true) || super.deleteSurroundingTextInCodePoints(i4, i10);
    }
}
