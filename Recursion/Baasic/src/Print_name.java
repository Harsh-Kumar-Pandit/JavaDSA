import java.util.Scanner;

public class Print_name {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        print_name(1, n);
    }
    public static void print_name(int i, int n){
        if (i > n){
            return;
        }
        System.out.println("SDE");
        print_name(i + 1, n);
    }
}
/*
RECURSION TREE (n = 3)

print_name(1,3)
    |
    └── print_name(2,3)
            |
            └── print_name(3,3)
                    |
                    └── print_name(4,3)
                            |
                            └── Base Case Hit
                                return


DETAILED EXECUTION

Call 1:
print_name(1,3)

i = 1
1 > 3 ? No

Print: SDE

Calls:
print_name(2,3)


Call 2:
print_name(2,3)

i = 2
2 > 3 ? No

Print: SDE

Calls:
print_name(3,3)


Call 3:
print_name(3,3)

i = 3
3 > 3 ? No

Print: SDE

Calls:
print_name(4,3)


Call 4:
print_name(4,3)

i = 4
4 > 3 ? Yes

Base Case reached

return;


--------------------------------------------------
STACK MEMORY GROWTH
--------------------------------------------------

After Call 1:

TOP
┌─────────────────┐
│ print_name(1,3) │
└─────────────────┘


After Call 2:

TOP
┌─────────────────┐
│ print_name(2,3) │
├─────────────────┤
│ print_name(1,3) │
└─────────────────┘


After Call 3:

TOP
┌─────────────────┐
│ print_name(3,3) │
├─────────────────┤
│ print_name(2,3) │
├─────────────────┤
│ print_name(1,3) │
└─────────────────┘


After Call 4:

TOP
┌─────────────────┐
│ print_name(4,3) │
├─────────────────┤
│ print_name(3,3) │
├─────────────────┤
│ print_name(2,3) │
├─────────────────┤
│ print_name(1,3) │
└─────────────────┘


--------------------------------------------------
STACK UNWINDING
--------------------------------------------------

Base Case:

print_name(4,3)
returns

TOP
┌─────────────────┐
│ print_name(3,3) │
├─────────────────┤
│ print_name(2,3) │
├─────────────────┤
│ print_name(1,3) │
└─────────────────┘


print_name(3,3)
has no code after recursive call

returns

TOP
┌─────────────────┐
│ print_name(2,3) │
├─────────────────┤
│ print_name(1,3) │
└─────────────────┘


print_name(2,3)
returns

TOP
┌─────────────────┐
│ print_name(1,3) │
└─────────────────┘


print_name(1,3)
returns

Stack Empty


--------------------------------------------------
IMPORTANT
--------------------------------------------------

return;

DOES NOT RETURN A VALUE.

It only means:

"My work is finished.
Remove me from stack and
go back to the caller."

Time Complexity  : O(n)
Space Complexity : O(n)

Reason:
n function calls are stored in stack.
*/