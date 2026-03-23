    .globl garble
garble:
    enter $(8 * 68), $0
    movq %rcx, -8(%rbp)
    movq %rdx, -16(%rbp)
    /* nop */
    /* nop */
    /* $t3 = 0 */
    movq $0, %r10
    movq %r10, -24(%rbp)
    /* $tmp2 = $t3 */
    movq -24(%rbp), %r10
    movq %r10, -32(%rbp)
    /* nop */
    /* $t5 = 0 */
    movq $0, %r10
    movq %r10, -40(%rbp)
    /* $count4 = $t5 */
    movq -40(%rbp), %r10
    movq %r10, -48(%rbp)
    /* nop */
L7:
    /* nop */
    /* $t6 = true */
    movq $1, %r10
    movq %r10, -56(%rbp)
    /* jump $t6 */
    movq -56(%rbp), %r10
    cmp $1, %r10
    je L1
L4:
    /* nop */
    /* nop */
    /* $t52 = 0 */
    movq $0, %r10
    movq %r10, -416(%rbp)
    /* $out51 = $t52 */
    movq -416(%rbp), %r10
    movq %r10, -424(%rbp)
    /* nop */
L17:
    /* nop */
    /* nop */
    /* $t53 = 0 */
    movq $0, %r10
    movq %r10, -432(%rbp)
    /* $t54 = $count4 != $t53 */
    movq $0, %r10
    movq $1, %rax
    movq -48(%rbp), %r11
    cmp -432(%rbp), %r11
    cmovne %rax, %r10
    movq %r10, -440(%rbp)
    /* jump $t54 */
    movq -440(%rbp), %r10
    cmp $1, %r10
    je L16
    /* nop */
    /* nop */
    /* return $out51 */
    movq -424(%rbp), %rax
    leave
    ret
L16:
    /* nop */
    /* $t57 = 2 */
    movq $2, %r10
    movq %r10, -448(%rbp)
    /* $t58 = $out51 * $t57 */
    movq -424(%rbp), %r10
    imulq -448(%rbp), %r10
    movq %r10, -456(%rbp)
    /* nop */
    /* nop */
    /* $t59 = 2 */
    movq $2, %r10
    movq %r10, -464(%rbp)
    /* $t60 = $tmp2 / $t59 */
    movq -32(%rbp), %rax
    cqto
    idivq -464(%rbp)
    movq %rax, -472(%rbp)
    /* $t61 = 2 */
    movq $2, %r10
    movq %r10, -480(%rbp)
    /* $t62 = $t60 * $t61 */
    movq -472(%rbp), %r10
    imulq -480(%rbp), %r10
    movq %r10, -488(%rbp)
    /* $t63 = $tmp2 - $t62 */
    movq -32(%rbp), %r10
    subq -488(%rbp), %r10
    movq %r10, -496(%rbp)
    /* $t64 = $t58 + $t63 */
    movq -456(%rbp), %r10
    addq -496(%rbp), %r10
    movq %r10, -504(%rbp)
    /* $out51 = $t64 */
    movq -504(%rbp), %r10
    movq %r10, -424(%rbp)
    /* nop */
    /* $t65 = 2 */
    movq $2, %r10
    movq %r10, -512(%rbp)
    /* $t66 = $tmp2 / $t65 */
    movq -32(%rbp), %rax
    cqto
    idivq -512(%rbp)
    movq %rax, -520(%rbp)
    /* $tmp2 = $t66 */
    movq -520(%rbp), %r10
    movq %r10, -32(%rbp)
    /* nop */
    /* nop */
    /* $t55 = 1 */
    movq $1, %r10
    movq %r10, -528(%rbp)
    /* $t56 = $count4 - $t55 */
    movq -48(%rbp), %r10
    subq -528(%rbp), %r10
    movq %r10, -536(%rbp)
    /* $count4 = $t56 */
    movq -536(%rbp), %r10
    movq %r10, -48(%rbp)
    jmp L17
L1:
    /* nop */
    /* $t7 = 0 */
    movq $0, %r10
    movq %r10, -64(%rbp)
    /* $t8 = $in0 == $t7 */
    movq $0, %r10
    movq $1, %rax
    movq -8(%rbp), %r11
    cmp -64(%rbp), %r11
    cmove %rax, %r10
    movq %r10, -72(%rbp)
    /* jump $t8 */
    movq -72(%rbp), %r10
    cmp $1, %r10
    je L2
    /* $t9 = false */
    movq $0, %r10
    movq %r10, -96(%rbp)
L15:
    /* nop */
    /* jump $t9 */
    movq -96(%rbp), %r10
    cmp $1, %r10
    je L3
    /* nop */
L14:
    /* nop */
    /* nop */
    /* nop */
    /* nop */
    /* nop */
    /* $t15 = 2 */
    movq $2, %r10
    movq %r10, -112(%rbp)
    /* $t16 = $in0 / $t15 */
    movq -8(%rbp), %rax
    cqto
    idivq -112(%rbp)
    movq %rax, -120(%rbp)
    /* $t17 = 2 */
    movq $2, %r10
    movq %r10, -128(%rbp)
    /* $t18 = $t16 * $t17 */
    movq -120(%rbp), %r10
    imulq -128(%rbp), %r10
    movq %r10, -136(%rbp)
    /* $t19 = $in0 - $t18 */
    movq -8(%rbp), %r10
    subq -136(%rbp), %r10
    movq %r10, -144(%rbp)
    /* $a13 = $t19 */
    movq -144(%rbp), %r10
    movq %r10, -152(%rbp)
    /* nop */
    /* nop */
    /* $t20 = 2 */
    movq $2, %r10
    movq %r10, -160(%rbp)
    /* $t21 = $in21 / $t20 */
    movq -16(%rbp), %rax
    cqto
    idivq -160(%rbp)
    movq %rax, -168(%rbp)
    /* $t22 = 2 */
    movq $2, %r10
    movq %r10, -176(%rbp)
    /* $t23 = $t21 * $t22 */
    movq -168(%rbp), %r10
    imulq -176(%rbp), %r10
    movq %r10, -184(%rbp)
    /* $t24 = $in21 - $t23 */
    movq -16(%rbp), %r10
    subq -184(%rbp), %r10
    movq %r10, -192(%rbp)
    /* $b14 = $t24 */
    movq -192(%rbp), %r10
    movq %r10, -200(%rbp)
    /* nop */
    /* $t25 = 1 */
    movq $1, %r10
    movq %r10, -208(%rbp)
    /* $t26 = $a13 == $t25 */
    movq $0, %r10
    movq $1, %rax
    movq -152(%rbp), %r11
    cmp -208(%rbp), %r11
    cmove %rax, %r10
    movq %r10, -216(%rbp)
    /* jump $t26 */
    movq -216(%rbp), %r10
    cmp $1, %r10
    je L5
    /* $t27 = false */
    movq $0, %r10
    movq %r10, -240(%rbp)
L13:
    /* nop */
    /* jump $t27 */
    movq -240(%rbp), %r10
    cmp $1, %r10
    je L6
    /* nop */
    /* $t34 = 0 */
    movq $0, %r10
    movq %r10, -328(%rbp)
    /* $t35 = $a13 == $t34 */
    movq $0, %r10
    movq $1, %rax
    movq -152(%rbp), %r11
    cmp -328(%rbp), %r11
    cmove %rax, %r10
    movq %r10, -336(%rbp)
    /* jump $t35 */
    movq -336(%rbp), %r10
    cmp $1, %r10
    je L8
    /* $t36 = false */
    movq $0, %r10
    movq %r10, -360(%rbp)
L12:
    /* nop */
    /* jump $t36 */
    movq -360(%rbp), %r10
    cmp $1, %r10
    je L9
    /* nop */
    /* $t43 = 2 */
    movq $2, %r10
    movq %r10, -400(%rbp)
    /* $t44 = $tmp2 * $t43 */
    movq -32(%rbp), %r10
    imulq -400(%rbp), %r10
    movq %r10, -408(%rbp)
    /* $tmp2 = $t44 */
    movq -408(%rbp), %r10
    movq %r10, -32(%rbp)
L11:
    /* nop */
L10:
    /* nop */
    /* nop */
    /* $t45 = 2 */
    movq $2, %r10
    movq %r10, -280(%rbp)
    /* $t46 = $in0 / $t45 */
    movq -8(%rbp), %rax
    cqto
    idivq -280(%rbp)
    movq %rax, -288(%rbp)
    /* $in0 = $t46 */
    movq -288(%rbp), %r10
    movq %r10, -8(%rbp)
    /* nop */
    /* $t47 = 2 */
    movq $2, %r10
    movq %r10, -296(%rbp)
    /* $t48 = $in21 / $t47 */
    movq -16(%rbp), %rax
    cqto
    idivq -296(%rbp)
    movq %rax, -304(%rbp)
    /* $in21 = $t48 */
    movq -304(%rbp), %r10
    movq %r10, -16(%rbp)
    /* nop */
    /* $t49 = 1 */
    movq $1, %r10
    movq %r10, -312(%rbp)
    /* $t50 = $count4 + $t49 */
    movq -48(%rbp), %r10
    addq -312(%rbp), %r10
    movq %r10, -320(%rbp)
    /* $count4 = $t50 */
    movq -320(%rbp), %r10
    movq %r10, -48(%rbp)
    /* nop */
    /* nop */
    jmp L7
L9:
    /* nop */
    /* $t39 = 2 */
    movq $2, %r10
    movq %r10, -368(%rbp)
    /* $t40 = $tmp2 * $t39 */
    movq -32(%rbp), %r10
    imulq -368(%rbp), %r10
    movq %r10, -376(%rbp)
    /* $t41 = 1 */
    movq $1, %r10
    movq %r10, -384(%rbp)
    /* $t42 = $t40 + $t41 */
    movq -376(%rbp), %r10
    addq -384(%rbp), %r10
    movq %r10, -392(%rbp)
    /* $tmp2 = $t42 */
    movq -392(%rbp), %r10
    movq %r10, -32(%rbp)
    jmp L11
L8:
    /* nop */
    /* $t37 = 1 */
    movq $1, %r10
    movq %r10, -344(%rbp)
    /* $t38 = $b14 == $t37 */
    movq $0, %r10
    movq $1, %rax
    movq -200(%rbp), %r11
    cmp -344(%rbp), %r11
    cmove %rax, %r10
    movq %r10, -352(%rbp)
    /* $t36 = $t38 */
    movq -352(%rbp), %r10
    movq %r10, -360(%rbp)
    jmp L12
L6:
    /* nop */
    /* $t30 = 2 */
    movq $2, %r10
    movq %r10, -248(%rbp)
    /* $t31 = $tmp2 * $t30 */
    movq -32(%rbp), %r10
    imulq -248(%rbp), %r10
    movq %r10, -256(%rbp)
    /* $t32 = 1 */
    movq $1, %r10
    movq %r10, -264(%rbp)
    /* $t33 = $t31 + $t32 */
    movq -256(%rbp), %r10
    addq -264(%rbp), %r10
    movq %r10, -272(%rbp)
    /* $tmp2 = $t33 */
    movq -272(%rbp), %r10
    movq %r10, -32(%rbp)
    jmp L10
L5:
    /* nop */
    /* $t28 = 0 */
    movq $0, %r10
    movq %r10, -224(%rbp)
    /* $t29 = $b14 == $t28 */
    movq $0, %r10
    movq $1, %rax
    movq -200(%rbp), %r11
    cmp -224(%rbp), %r11
    cmove %rax, %r10
    movq %r10, -232(%rbp)
    /* $t27 = $t29 */
    movq -232(%rbp), %r10
    movq %r10, -240(%rbp)
    jmp L13
L3:
    /* $t12 = true */
    movq $1, %r10
    movq %r10, -104(%rbp)
    /* jump $t12 */
    movq -104(%rbp), %r10
    cmp $1, %r10
    je L4
L2:
    /* nop */
    /* $t10 = 0 */
    movq $0, %r10
    movq %r10, -80(%rbp)
    /* $t11 = $in21 == $t10 */
    movq $0, %r10
    movq $1, %rax
    movq -16(%rbp), %r11
    cmp -80(%rbp), %r11
    cmove %rax, %r10
    movq %r10, -88(%rbp)
    /* $t9 = $t11 */
    movq -88(%rbp), %r10
    movq %r10, -96(%rbp)
    jmp L15
    .globl main
main:
    enter $(8 * 12), $0
    /* nop */
    /* nop */
    /* $t1 = 0 */
    movq $0, %r10
    movq %r10, -8(%rbp)
    /* $i0 = $t1 */
    movq -8(%rbp), %r10
    movq %r10, -16(%rbp)
L19:
    /* nop */
    /* nop */
    /* $t2 = 40 */
    movq $40, %r10
    movq %r10, -24(%rbp)
    /* $t3 = $i0 < $t2 */
    movq $0, %r10
    movq $1, %rax
    movq -16(%rbp), %r11
    cmp -24(%rbp), %r11
    cmovl %rax, %r10
    movq %r10, -32(%rbp)
    /* jump $t3 */
    movq -32(%rbp), %r10
    cmp $1, %r10
    je L18
    /* nop */
    /* return $t11 */
    movq -96(%rbp), %rax
    leave
    ret
L18:
    /* nop */
    /* $t7 = call Symbol(readChar:func(TypeList()):int) () */
    subq $32, %rsp
    call readChar
    addq $32, %rsp
    movq %rax, -40(%rbp)
    /* $tmp6 = $t7 */
    movq -40(%rbp), %r10
    movq %r10, -48(%rbp)
    /* nop */
    /* $t8 = 7 */
    movq $7, %r10
    movq %r10, -56(%rbp)
    /* nop */
    /* $t9 = $t8 + $i0 */
    movq -56(%rbp), %r10
    addq -16(%rbp), %r10
    movq %r10, -64(%rbp)
    /* $t10 = call Symbol(garble:func(TypeList(int, int)):int) ($tmp6$t9) */
    subq $32, %rsp
    movq -48(%rbp), %rcx
    movq -64(%rbp), %rdx
    call garble
    addq $32, %rsp
    movq %rax, -72(%rbp)
    /* call Symbol(printChar:func(TypeList(int)):void) ($t10) */
    subq $32, %rsp
    movq -72(%rbp), %rcx
    call printChar
    addq $32, %rsp
    /* nop */
    /* nop */
    /* $t4 = 1 */
    movq $1, %r10
    movq %r10, -80(%rbp)
    /* $t5 = $i0 + $t4 */
    movq -16(%rbp), %r10
    addq -80(%rbp), %r10
    movq %r10, -88(%rbp)
    /* $i0 = $t5 */
    movq -88(%rbp), %r10
    movq %r10, -16(%rbp)
    jmp L19
