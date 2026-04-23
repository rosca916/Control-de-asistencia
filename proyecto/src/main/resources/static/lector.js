const socket = new SockJS("http://localhost:8080/ws");
const stompClient = Stomp.over(socket);

stompClient.subscribe({},function (){

    stompClient.subscribe("/topic/rfid", function (message){

        const uid = message.body;

        document.getElementById("uid").innerText = uid;
    })
})