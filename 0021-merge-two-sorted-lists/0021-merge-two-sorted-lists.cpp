/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode() : val(0), next(nullptr) {}
 *     ListNode(int x) : val(x), next(nullptr) {}
 *     ListNode(int x, ListNode *next) : val(x), next(next) {}
 * };
 */
class Solution {
private:
    void display(ListNode* head){
        while(head!=NULL){
            cout<<head->val<<" ";
            head=head->next;
        }cout<<endl;
    }
public:
    ListNode* mergeTwoLists(ListNode* list1, ListNode* list2) {
        ListNode* dummy=new ListNode(0);
        ListNode* tail=dummy;
        ListNode* temp=list1;
        ListNode* temp2=list2;
        while(temp!=NULL&&temp2!=NULL){
            if(temp->val<=temp2->val){
                tail->next=temp;
                temp=temp->next;
            }else{
                tail->next=temp2;
                temp2=temp2->next;
            }
            tail=tail->next;
        }
        while(temp!=NULL){
            tail->next=temp;
            temp=temp->next;
            tail=tail->next;
        }
        while(temp2!=NULL){
            tail->next=temp2;
            temp2=temp2->next;
            tail=tail->next;
        }
        return dummy->next;
    }
};