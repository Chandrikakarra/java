#include <stdio.h>
#include <stdlib.h>
struct node {
    int data;
    struct node* next;
};

int main() {
    // Create a new node using malloc
    struct node* newNode = (struct node*)malloc(sizeof(struct node));

    // Check for successful allocation
    if (newNode == NULL) {
        printf("Memory allocation failed\n");
        return 1;
    }

    // Initialize the node
    newNode->data = 100;       // You can assign any value
    newNode->next = NULL;      // Points to nothing for now

    // Print the node's data
    printf("Node created with data: %d\n", newNode->data);

    return 0;
}