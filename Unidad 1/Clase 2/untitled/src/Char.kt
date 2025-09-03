fun main(){
   val letra: Char = 'a'
   val digito: Char = '7'

   val esLetra= letra.isLetter() //devuelve un true
   val esDigito= digito.isDigit()

   val mayus = letra.uppercaseChar() // devuelve una letra A mayuscula
   var cursor = 'b' //variable para modificar
   cursor++

   println("letra = $letra, (es letra) = $esLetra, digito = $digito, (es digito) = $esDigito, mayus = $mayus, cursor = $cursor")
}