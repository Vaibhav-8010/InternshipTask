// Small JavaScript enhancements for the mobile menu and live form preview.

const menuToggle = document.getElementById("menuToggle");
const mainNav = document.getElementById("mainNav");

if (menuToggle && mainNav) {
    menuToggle.addEventListener("click", function () {
        const isOpen = mainNav.classList.toggle("open");
        menuToggle.setAttribute("aria-expanded", String(isOpen));
        menuToggle.textContent = isOpen ? "✕" : "☰";
    });
}

const studentForm = document.getElementById("studentForm");

if (studentForm) {
    const fullName = document.getElementById("fullName");
    const email = document.getElementById("email");
    const phone = document.getElementById("phone");
    const course = document.getElementById("course");
    const formMessage = document.getElementById("formMessage");

    const previewName = document.getElementById("previewName");
    const previewInitials = document.getElementById("previewInitials");
    const previewEmail = document.getElementById("previewEmail");
    const previewPhone = document.getElementById("previewPhone");
    const previewCourse = document.getElementById("previewCourse");
    const previewGender = document.getElementById("previewGender");

    function getInitials(name) {
        const words = name.trim().split(/\s+/).filter(Boolean);
        if (words.length === 0) return "ST";
        return words.slice(0, 2).map(word => word[0].toUpperCase()).join("");
    }

    function updatePreview() {
        const name = fullName.value.trim();

        previewName.textContent = name || "Student Name";
        previewInitials.textContent = getInitials(name);
        previewEmail.textContent = email.value.trim() || "Not entered";
        previewPhone.textContent = phone.value.trim() || "Not entered";
        previewCourse.textContent = course.value || "Not selected";

        const selectedGender = studentForm.querySelector('input[name="gender"]:checked');
        previewGender.textContent = selectedGender ? selectedGender.value : "Not selected";
    }

    studentForm.addEventListener("input", updatePreview);
    studentForm.addEventListener("change", updatePreview);

    studentForm.addEventListener("submit", function (event) {
        event.preventDefault();

        if (!studentForm.checkValidity()) {
            studentForm.reportValidity();
            return;
        }

        const name = fullName.value.trim();
        formMessage.textContent = "Registration form completed for " + name + ". This is a demo; no data was sent to a server.";
    });

    studentForm.addEventListener("reset", function () {
        formMessage.textContent = "";
        // Wait for the browser to clear the fields before refreshing the preview.
        setTimeout(updatePreview, 0);
    });

    updatePreview();
}
