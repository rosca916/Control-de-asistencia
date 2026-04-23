const socket = new SockJS("http://localhost:8080/ws");
const stompClient = Stomp.over(socket);

stompClient.connect({},function (){

    stompClient.subscribe("/topic/rfid", function (message){

        const uid = message.body;

        document.getElementById("uid").value = uid;

        const input = document.getElementById("uidInput");
        if (input) {
            input.value = uid;
        }
    })
})