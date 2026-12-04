package b;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    static final Logger logger = Logger.getLogger(n.class.getName());

    private n() {
    }

    public static e c(v vVar) {
        return new q(vVar);
    }

    public static d b(u uVar) {
        return new p(uVar);
    }

    public static u d(OutputStream outputStream) {
        return a(outputStream, new w());
    }

    private static u a(final OutputStream outputStream, final w wVar) {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        if (wVar == null) {
            throw new IllegalArgumentException("timeout == null");
        }
        return new u() { // from class: b.n.1
            @Override // b.u
            public void b(c cVar, long j) throws IOException {
                x.b(cVar.size, 0L, j);
                while (j > 0) {
                    wVar.aGj();
                    r rVar = cVar.dSl;
                    int iMin = (int) Math.min(j, rVar.limit - rVar.pos);
                    outputStream.write(rVar.data, rVar.pos, iMin);
                    rVar.pos += iMin;
                    long j2 = iMin;
                    j -= j2;
                    cVar.size -= j2;
                    if (rVar.pos == rVar.limit) {
                        cVar.dSl = rVar.aGu();
                        s.b(rVar);
                    }
                }
            }

            @Override // b.u, java.io.Flushable
            public void flush() throws IOException {
                outputStream.flush();
            }

            @Override // b.u, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                outputStream.close();
            }

            @Override // b.u
            public w aDS() {
                return wVar;
            }

            public String toString() {
                return "sink(" + outputStream + ")";
            }
        };
    }

    public static u c(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        if (socket.getOutputStream() == null) {
            throw new IOException("socket's output stream == null");
        }
        a aVarE = e(socket);
        return aVarE.a(a(socket.getOutputStream(), aVarE));
    }

    public static v s(InputStream inputStream) {
        return a(inputStream, new w());
    }

    private static v a(final InputStream inputStream, final w wVar) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (wVar == null) {
            throw new IllegalArgumentException("timeout == null");
        }
        return new v() { // from class: b.n.2
            @Override // b.v
            public long a(c cVar, long j) throws IOException {
                if (j < 0) {
                    throw new IllegalArgumentException("byteCount < 0: " + j);
                }
                if (j == 0) {
                    return 0L;
                }
                try {
                    wVar.aGj();
                    r rVarOT = cVar.oT(1);
                    int i = inputStream.read(rVarOT.data, rVarOT.limit, (int) Math.min(j, 8192 - rVarOT.limit));
                    if (i == -1) {
                        return -1L;
                    }
                    rVarOT.limit += i;
                    long j2 = i;
                    cVar.size += j2;
                    return j2;
                } catch (AssertionError e) {
                    if (n.a(e)) {
                        throw new IOException(e);
                    }
                    throw e;
                }
            }

            @Override // b.v, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                inputStream.close();
            }

            @Override // b.v
            public w aDS() {
                return wVar;
            }

            public String toString() {
                return "source(" + inputStream + ")";
            }
        };
    }

    public static v U(File file) throws FileNotFoundException {
        if (file == null) {
            throw new IllegalArgumentException("file == null");
        }
        return s(new FileInputStream(file));
    }

    public static u V(File file) throws FileNotFoundException {
        if (file == null) {
            throw new IllegalArgumentException("file == null");
        }
        return d(new FileOutputStream(file));
    }

    public static u W(File file) throws FileNotFoundException {
        if (file == null) {
            throw new IllegalArgumentException("file == null");
        }
        return d(new FileOutputStream(file, true));
    }

    public static u aGq() {
        return new u() { // from class: b.n.3
            @Override // b.u, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
            }

            @Override // b.u, java.io.Flushable
            public void flush() throws IOException {
            }

            @Override // b.u
            public void b(c cVar, long j) throws IOException {
                cVar.ck(j);
            }

            @Override // b.u
            public w aDS() {
                return w.dSP;
            }
        };
    }

    public static v d(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        if (socket.getInputStream() == null) {
            throw new IOException("socket's input stream == null");
        }
        a aVarE = e(socket);
        return aVarE.a(a(socket.getInputStream(), aVarE));
    }

    private static a e(final Socket socket) {
        return new a() { // from class: b.n.4
            @Override // b.a
            protected IOException i(@Nullable IOException iOException) {
                SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
                if (iOException != null) {
                    socketTimeoutException.initCause(iOException);
                }
                return socketTimeoutException;
            }

            @Override // b.a
            protected void aDr() {
                try {
                    socket.close();
                } catch (AssertionError e) {
                    if (n.a(e)) {
                        n.logger.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e);
                        return;
                    }
                    throw e;
                } catch (Exception e2) {
                    n.logger.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e2);
                }
            }
        };
    }

    static boolean a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }
}
