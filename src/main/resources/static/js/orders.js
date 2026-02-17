// Orders Management JavaScript

function calculatePrice() {
    showNotification('Calculating price with AI agent...', 'info');

    // Get form data
    const productType = document.querySelector('select[name="productType"]')?.value || 'coozie';
    const quantity = document.querySelector('input[name="quantity"]')?.value || 1;

    API.post('/api/agents/order/calculate-price', {
        parameters: {
            productType: productType,
            quantity: parseInt(quantity)
        }
    })
    .then(result => {
        if (result.success) {
            const data = result.data;
            showNotification(
                `Recommended price: $${data.recommendedPrice} (Material: $${data.materialCost}, Labor: $${data.laborCost})`,
                'success'
            );
        } else {
            showNotification('Failed to calculate price', 'warning');
        }
    })
    .catch(error => {
        console.error('Error:', error);
        showNotification('Failed to calculate price', 'danger');
    });
}

function updateOrderStatus(orderId, newStatus) {
    API.post(`/orders/${orderId}/status`, { status: newStatus })
        .then(() => {
            showNotification('Order status updated', 'success');
            location.reload();
        })
        .catch(error => {
            showNotification('Failed to update order status', 'danger');
        });
}
