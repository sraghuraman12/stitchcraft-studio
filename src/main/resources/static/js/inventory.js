// Inventory Management JavaScript

function viewFabric(id) {
    API.get(`/inventory/fabrics/${id}`)
        .then(fabric => {
            showFabricDetails(fabric);
        })
        .catch(error => {
            showNotification('Failed to load fabric details', 'danger');
        });
}

function deleteFabric(id) {
    if (confirm('Are you sure you want to delete this fabric?')) {
        API.delete(`/inventory/fabrics/${id}`)
            .then(() => {
                showNotification('Fabric deleted successfully', 'success');
                location.reload();
            })
            .catch(error => {
                showNotification('Failed to delete fabric', 'danger');
            });
    }
}

function showFabricDetails(fabric) {
    const modal = new bootstrap.Modal(document.createElement('div'));
    // Implementation for showing fabric details in modal
    showNotification(`Viewing fabric: ${fabric.name}`, 'info');
}
