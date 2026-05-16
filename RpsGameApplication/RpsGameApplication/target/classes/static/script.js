// DARK MODE

function toggleDarkMode() {

    document.body.classList.toggle("dark-mode");

    localStorage.setItem(
        "darkMode",
        document.body.classList.contains("dark-mode")
    );
}

// PLAY SOUND FUNCTION

function playSound(id) {

    let audio = document.getElementById(id);

    if(audio){

        audio.currentTime = 0;

        audio.play()
            .then(() => {})
            .catch(error => console.log(error));
    }
}

// PAGE LOAD

window.onload = function () {

    // RESTORE DARK MODE

    if(localStorage.getItem("darkMode") === "true") {

        document.body.classList.add("dark-mode");
    }

    // TIMER

    let timeLeft = 30;

    setInterval(function () {

        let timer = document.getElementById("timer");

        if(timer){

            timer.innerHTML = timeLeft;

            timeLeft--;

            if(timeLeft < 0){

                alert("⏰ Time Over!");

                timeLeft = 30;
            }
        }

    },1000);

    // BUTTON CLICK SOUND

    document.querySelectorAll("button").forEach(btn => {

        btn.addEventListener("click", () => {

            playSound("clickSound");
        });

    });

    // RESULT SOUND

    const result = document.querySelector(".result-text");

    if(result){

        let text = result.innerText.toLowerCase();

        if(text.includes("win")){

            playSound("winSound");
        }
        else if(text.includes("lose")){

            playSound("loseSound");
        }
        else if(text.includes("draw")){

            playSound("drawSound");
        }
    }
};