public class musica


private String nome;
private String artista;
private String album;
private Int duracao;
private String genero;

//contrutor
public musica(String nome, String artista, String album, int duracao, String genero);
this.nome = nome;
this.artista = artista;
this.album = album;
this.duracao = duracao;
this.genero = genero;


//metodo
public String getNome() {
    return nome;
}
public void setNome(String nome) {
    this.nome = nome;
}
public String getArtista() {
    return artista;
}
public void setArtista(String artista) {
    this.artista = artista;
}
public String getAlbum() {
    return album;
}
public void setAlbum(String album) {
    this.album = album;
}
public Int getDuracao() {
    return duracao;
}
public void setDuracao(Int duracao) {
    this.duracao = duracao;
}
public String getGenero() {
    return genero;
}

public void setGenero(String genero) {
    this.genero = genero;
}



public void tocar(){
    System.out.println("musica tocando");
}
 
public void parar(){
    System.out.println("musica parada");

}

