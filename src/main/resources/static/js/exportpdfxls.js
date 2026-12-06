function getTablaLimpia() {
    const original = document.getElementById("tablaExport");
    const clon = original.cloneNode(true);
    // Quitar columnas de acciones (últimas 2)
    clon.querySelectorAll("tr").forEach(fila => {
        fila.deleteCell(-1);
        fila.deleteCell(-1);
    });
    return clon;
}

function alertExito() {
    if (typeof Swal !== "undefined") {
        Swal.fire({
            position: "top",
            icon: "success",
            title: "Archivo descargado",
            showConfirmButton: false,
            timer: 1500
        });
    }
}

function exportarExcel() {
    const libro = XLSX.utils.table_to_book(getTablaLimpia(), { sheet: "Naughty" });
    XLSX.writeFile(libro, "Naughty.xlsx");
    alertExito();
}

function exportarPDF() {
    const { jsPDF } = window.jspdf;
    const doc = new jsPDF({ orientation: "landscape" }); // tabla ancha
    doc.autoTable({
        html: getTablaLimpia(),
        startY: 20,
        theme: "grid",
        headStyles: { fillColor: [41, 128, 185] }
    });
    doc.save("Questions.pdf");
    alertExito();
}