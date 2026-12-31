public class ordenacao {
    int vet[];
    int tl;

    public ordenacao(int vet[]){
        this.vet = vet;
        tl = vet.length;
    }

    public void exibir(){
        for (int i = 0; i < tl; i++) {
            System.out.print(vet[i] + " ");
        }
        System.out.println();
    }

    public void bolha (){
        int tl2=tl, aux;
        boolean flag = true;
        while(tl2>1 && flag){
            flag = false;
            for (int i = 0; i < tl2-1; i++) {
                if(vet[i] > vet[i+1]){
                    aux=vet[i];
                    vet[i] = vet[i+1];
                    vet[i+1] = aux;
                    flag = true;
                }
            }
            tl2--;
        }
    }


    public void heap(){
        int tl2 = tl, pai, f1,f2,maiorF,aux;
        while(tl2 > 1){
            for(pai=tl2/2-1;pai>=0;pai--){
                f1=2*pai+1;
                f2=f1+1;
                maiorF=f1;
                if(f2<tl2 && vet[f2] > vet[f1]){
                    maiorF=f2;
                }
                if (vet[maiorF] > vet[pai]){
                    aux = vet[maiorF];
                    vet[maiorF] = vet[pai];
                    vet[pai] = aux;
                }
            }
            tl2--;
            aux = vet[0];
            vet[0] = vet[tl2];
            vet[tl2] = aux;
        }
    }

    private int distancia(int tl){
        int distancia=1;
        while(distancia < tl){
            distancia=distancia*3+1;
        }
        return distancia/3;
    }

    public void shell(){
        int dist = distancia(tl);
        int aux, pos;

        while(dist > 0){
            for(int i=dist;i<tl;i++){
                pos = i;
                aux = vet[pos];
                while(pos>=dist && aux < vet[pos-dist]){
                    vet[pos] = vet[pos-dist];
                    pos = pos-dist;
                }
                vet[pos]=aux;
            }
            dist = dist/3;
        }
    }

    private void particao(int vet1[], int vet2[]){
        int tam =tl/2;
        for(int i=0;i<tam;i++){
            vet1[i] = vet[i];
            vet2[i] = vet[i+tam];
        }
    }

    private void fusao(int vet1[], int vet2[], int seq){
        int i=0,j=0,k=0,tam=seq;
        while(k<tl){
            while(i<seq && j<seq){
                if(vet1[i]<vet2[j]){
                    vet[k++] = vet1[i++];
                }
                else{
                    vet[k++] = vet2[j++];
                }
            }
            while(i<seq){
                vet[k++] = vet1[i++];
            }
            while(j<seq){
                vet[k++] = vet2[j++];
            }
            seq = seq+tam;
        }
    }

    public void merge(){ //so funciona se o tl for potencia de 2
        int vet1[] = new int[tl/2];
        int vet2[] = new int[tl/2];
        int seq = 1;
        while(seq < tl){
            particao(vet1,vet2);
            fusao(vet1,vet2,seq);
            seq=seq*2;
        }
    }

    public void mergeSort(){ //SEGUNDA IMPLEMENTACAO
        int aux[] = new int[tl];
        mergeMelhor(0, tl-1, aux);
    }

    private void mergeMelhor(int esq, int dir, int aux[]){
        if (esq<dir){
            int meio = (esq + dir)/2;
            mergeMelhor(esq, meio, aux);
            mergeMelhor(meio+1, dir, aux);
            fusaoMerge(esq,meio,meio+1,dir,aux);
        }
    }

    public void fusaoMerge(int ini1, int fim1, int ini2, int fim2, int aux[]){
        int i = ini1, j = ini2, k=0;
        while(i<=fim1&&j<=fim2){
            if(vet[i]<vet[j]){
                aux[k++] = vet[i++];
            }
            else{
                aux[k++] = vet[j++];
            }
        }
        while(i<=fim1){
            aux[k++] = vet[i++];
        }
        while(j<=fim2){
            aux[k++] = vet[j++];
        }
        for(i=0;i<k;i++){
            vet[i+ini1]=aux[i];
        }
    }
}
