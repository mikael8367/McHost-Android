package d0;

import android.view.KeyEvent;
import cf.pj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19232a;

    public /* synthetic */ w0(int i4) {
        this.f19232a = i4;
    }

    public final int a(KeyEvent keyEvent) {
        switch (this.f19232a) {
            case 0:
                x0 x0Var = x0.f19244a;
                if (!((Boolean) x0Var.invoke(new l1.b(keyEvent))).booleanValue() || !keyEvent.isShiftPressed()) {
                    if (((Boolean) x0Var.invoke(new l1.b(keyEvent))).booleanValue()) {
                        long jE = pj.e(keyEvent.getKeyCode());
                        if (!(l1.a.a(jE, f1.f19034b) ? true : l1.a.a(jE, f1.f19048q))) {
                            if (!l1.a.a(jE, f1.f19036d)) {
                                if (!l1.a.a(jE, f1.f19038f)) {
                                    if (l1.a.a(jE, f1.f19033a)) {
                                        return 26;
                                    }
                                    if (!l1.a.a(jE, f1.f19037e)) {
                                        return l1.a.a(jE, f1.f19039g) ? 46 : 0;
                                    }
                                }
                                return 19;
                            }
                            return 18;
                        }
                        return 17;
                    }
                    if (keyEvent.isCtrlPressed()) {
                        return 0;
                    }
                    if (keyEvent.isShiftPressed()) {
                        long jE2 = pj.e(keyEvent.getKeyCode());
                        if (l1.a.a(jE2, f1.f19041i)) {
                            return 27;
                        }
                        if (l1.a.a(jE2, f1.j)) {
                            return 28;
                        }
                        if (l1.a.a(jE2, f1.f19042k)) {
                            return 29;
                        }
                        if (l1.a.a(jE2, f1.f19043l)) {
                            return 30;
                        }
                        if (l1.a.a(jE2, f1.f19044m)) {
                            return 31;
                        }
                        if (l1.a.a(jE2, f1.f19045n)) {
                            return 32;
                        }
                        if (l1.a.a(jE2, f1.f19046o)) {
                            return 39;
                        }
                        if (l1.a.a(jE2, f1.f19047p)) {
                            return 40;
                        }
                        if (!l1.a.a(jE2, f1.f19048q)) {
                            return 0;
                        }
                    } else {
                        long jE3 = pj.e(keyEvent.getKeyCode());
                        if (l1.a.a(jE3, f1.f19041i)) {
                            return 1;
                        }
                        if (l1.a.a(jE3, f1.j)) {
                            return 2;
                        }
                        if (l1.a.a(jE3, f1.f19042k)) {
                            return 11;
                        }
                        if (l1.a.a(jE3, f1.f19043l)) {
                            return 12;
                        }
                        if (l1.a.a(jE3, f1.f19044m)) {
                            return 13;
                        }
                        if (l1.a.a(jE3, f1.f19045n)) {
                            return 14;
                        }
                        if (l1.a.a(jE3, f1.f19046o)) {
                            return 7;
                        }
                        if (l1.a.a(jE3, f1.f19047p)) {
                            return 8;
                        }
                        if (l1.a.a(jE3, f1.f19049r)) {
                            return 44;
                        }
                        if (l1.a.a(jE3, f1.f19050s)) {
                            return 20;
                        }
                        if (l1.a.a(jE3, f1.f19051t)) {
                            return 21;
                        }
                        if (!l1.a.a(jE3, f1.f19052u)) {
                            if (!l1.a.a(jE3, f1.f19053v)) {
                                if (!l1.a.a(jE3, f1.f19054w)) {
                                    return l1.a.a(jE3, f1.f19055x) ? 45 : 0;
                                }
                                return 17;
                            }
                            return 19;
                        }
                    }
                    return 18;
                }
                if (!l1.a.a(pj.e(keyEvent.getKeyCode()), f1.f19039g)) {
                    return 0;
                }
                return 47;
            default:
                int i4 = 0;
                if (keyEvent.isShiftPressed() && keyEvent.isAltPressed()) {
                    long jE4 = pj.e(keyEvent.getKeyCode());
                    if (l1.a.a(jE4, f1.f19041i)) {
                        i4 = 41;
                    } else if (l1.a.a(jE4, f1.j)) {
                        i4 = 42;
                    } else if (l1.a.a(jE4, f1.f19042k)) {
                        i4 = 33;
                    } else if (l1.a.a(jE4, f1.f19043l)) {
                        i4 = 34;
                    }
                } else if (keyEvent.isAltPressed()) {
                    long jE5 = pj.e(keyEvent.getKeyCode());
                    if (l1.a.a(jE5, f1.f19041i)) {
                        i4 = 9;
                    } else if (l1.a.a(jE5, f1.j)) {
                        i4 = 10;
                    } else if (l1.a.a(jE5, f1.f19042k)) {
                        i4 = 15;
                    } else if (l1.a.a(jE5, f1.f19043l)) {
                        i4 = 16;
                    }
                }
                if (i4 != 0) {
                    return i4;
                }
                r8.i iVar = y0.f19257a;
                iVar.getClass();
                int i10 = 0;
                if (keyEvent.isShiftPressed() && keyEvent.isCtrlPressed()) {
                    long jE6 = pj.e(keyEvent.getKeyCode());
                    if (l1.a.a(jE6, f1.f19041i)) {
                        i10 = 35;
                    } else if (l1.a.a(jE6, f1.j)) {
                        i10 = 36;
                    } else if (l1.a.a(jE6, f1.f19042k)) {
                        i10 = 38;
                    } else if (l1.a.a(jE6, f1.f19043l)) {
                        i10 = 37;
                    }
                } else if (keyEvent.isCtrlPressed()) {
                    long jE7 = pj.e(keyEvent.getKeyCode());
                    if (l1.a.a(jE7, f1.f19041i)) {
                        i10 = 4;
                    } else if (l1.a.a(jE7, f1.j)) {
                        i10 = 3;
                    } else if (l1.a.a(jE7, f1.f19042k)) {
                        i10 = 6;
                    } else if (l1.a.a(jE7, f1.f19043l)) {
                        i10 = 5;
                    } else if (l1.a.a(jE7, f1.f19035c)) {
                        i10 = 20;
                    } else if (l1.a.a(jE7, f1.f19051t)) {
                        i10 = 23;
                    } else if (l1.a.a(jE7, f1.f19050s)) {
                        i10 = 22;
                    } else if (l1.a.a(jE7, f1.f19040h)) {
                        i10 = 43;
                    }
                } else if (keyEvent.isShiftPressed()) {
                    long jE8 = pj.e(keyEvent.getKeyCode());
                    if (l1.a.a(jE8, f1.f19046o)) {
                        i10 = 41;
                    } else if (l1.a.a(jE8, f1.f19047p)) {
                        i10 = 42;
                    }
                } else if (keyEvent.isAltPressed()) {
                    long jE9 = pj.e(keyEvent.getKeyCode());
                    if (l1.a.a(jE9, f1.f19050s)) {
                        i10 = 24;
                    } else if (l1.a.a(jE9, f1.f19051t)) {
                        i10 = 25;
                    }
                }
                return i10 == 0 ? ((w0) iVar.f31512a).a(keyEvent) : i10;
        }
    }
}
