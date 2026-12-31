public class No
{
    public static int n;
    private int vInfo[];
    private int vPos[];
    private No vLig[];
    private No prox;
    private boolean folha;
    private int tl;

    public No(boolean folha)
    {
        vInfo = new int[No.n + 1];
        vPos = new int[No.n + 1];
        vLig = new No[No.n + 2];
        prox = null;
        this.folha = folha;
        tl = 0;
    }

    public int procurarPosicao(int info)
    {
        int pos = 0;
        while(pos < tl && info > vInfo[pos])
            pos++;
        return pos;
    }

    public void remanejarFolha(int pos)
    {
        for(int i = tl; i > pos; i--)
        {
            vInfo[i] = vInfo[i-1];
            vPos[i] = vPos[i-1];
        }
    }

    public void remanejarInterno(int pos)
    {
        for(int i = tl; i > pos; i--)
            vInfo[i] = vInfo[i-1];
        for(int i = tl + 1; i > pos + 1; i--)
            vLig[i] = vLig[i-1];
    }

    public void removerChaveFolha(int p)
    {
        for(int i = p; i < tl - 1; i++)
        {
            vInfo[i] = vInfo[i+1];
            vPos[i] = vPos[i+1];
        }
        tl--;
    }

    public void removerChaveInterno(int p)
    {
        for(int i = p; i < tl - 1; i++)
            vInfo[i] = vInfo[i+1];
        for(int i = p + 1; i < tl; i++)
            vLig[i] = vLig[i+1];
        tl--;
    }

    public void abrirFrente()
    {
        for(int i = tl; i > 0; i--)
            vInfo[i] = vInfo[i-1];
        for(int i = tl + 1; i > 0; i--)
            vLig[i] = vLig[i-1];
    }

    public void removerFrenteInterno()
    {
        for(int i = 0; i < tl - 1; i++)
            vInfo[i] = vInfo[i+1];
        for(int i = 0; i < tl; i++)
            vLig[i] = vLig[i+1];
        tl--;
    }

    public int getvInfo(int p) {
        return vInfo[p];
    }

    public void setvInfo(int p, int info) {
        vInfo[p] = info;
    }

    public int getvPos(int p) {
        return vPos[p];
    }

    public void setvPos(int p, int posArq) {
        vPos[p] = posArq;
    }

    public No getvLig(int p) {
        return vLig[p];
    }

    public void setvLig(int p, No lig) {
        vLig[p] = lig;
    }

    public No getProx() {
        return prox;
    }

    public void setProx(No prox) {
        this.prox = prox;
    }

    public boolean isFolha() {
        return folha;
    }

    public int getTl() {
        return tl;
    }

    public void setTl(int tl) {
        this.tl = tl;
    }
}
