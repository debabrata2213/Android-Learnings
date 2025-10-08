import kotlin.concurrent.thread

//executes in main thread
fun main(){
    println("Main starts: ${Thread.currentThread().name}")

    thread { 
         //creates a background thread
        println("Background work starts : ${Thread.currentThread().name}")
        Thread.sleep(1000)
        println("Background work ends : ${Thread.currentThread().name}")
    }

    println("Main ends: ${Thread.currentThread().name}")
}

//the application waits for all threads to complete, then ends.