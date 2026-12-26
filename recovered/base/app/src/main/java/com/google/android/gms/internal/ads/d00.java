package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketException;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d00 extends SSLSocketFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SSLSocketFactory f7070a = (SSLSocketFactory) SSLSocketFactory.getDefault();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e00 f7071b;

    public d00(e00 e00Var) {
        this.f7071b = e00Var;
    }

    public final void a(Socket socket) throws SocketException {
        e00 e00Var = this.f7071b;
        int i4 = e00Var.N;
        if (i4 > 0) {
            socket.setReceiveBufferSize(i4);
        }
        if (socket != null) {
            e00Var.O.add(socket);
        }
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i4) throws IOException {
        Socket socketCreateSocket = this.f7070a.createSocket(str, i4);
        a(socketCreateSocket);
        return socketCreateSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
        return this.f7070a.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
        return this.f7070a.getSupportedCipherSuites();
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i4, InetAddress inetAddress, int i10) throws IOException {
        Socket socketCreateSocket = this.f7070a.createSocket(str, i4, inetAddress, i10);
        a(socketCreateSocket);
        return socketCreateSocket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i4) throws IOException {
        Socket socketCreateSocket = this.f7070a.createSocket(inetAddress, i4);
        a(socketCreateSocket);
        return socketCreateSocket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i4, InetAddress inetAddress2, int i10) throws IOException {
        Socket socketCreateSocket = this.f7070a.createSocket(inetAddress, i4, inetAddress2, i10);
        a(socketCreateSocket);
        return socketCreateSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final Socket createSocket(Socket socket, String str, int i4, boolean z2) throws IOException {
        Socket socketCreateSocket = this.f7070a.createSocket(socket, str, i4, z2);
        a(socketCreateSocket);
        return socketCreateSocket;
    }
}
