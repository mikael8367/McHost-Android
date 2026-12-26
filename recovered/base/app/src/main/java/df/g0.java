package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sg.i f19876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final sg.i f19877b;

    static {
        sg.j jVar = sg.j.IGNORE_CASE;
        f19876a = new sg.i("^\\[[^\\]\\r\\n]+\\]\\s+\\[main/ERROR\\]:\\s+Incompatible mods found!$", 0);
        f19877b = new sg.i("^net\\.fabricmc\\.loader\\.impl\\.FormattedException:\\s+Some of your mods are incompatible with the game or each other!$", 0);
    }
}
