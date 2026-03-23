    .globl garble
garble:
    enter $(8 * 66), $0
    movq %rdi, -8(%rbp)
    movq %rsi, -16(%rbp)
    /* Nop */
    /* $t3 = 0 */
    movq $0, %r10
    movq %r10, -24(%rbp)
    /* $tmp2 = $t3 */
    movq -24(%rbp), %r10
    movq %r10, -32(%rbp)
    /* $t5 = 0 */
    movq $0, %r10
    movq %r10, -40(%rbp)
    /* $count4 = $t5 */
    movq -40(%rbp), %r10
    movq %r10, -48(%rbp)
    /* Nop */
L9:
    /* Nop */
    /* Nop */
    /* Nop */
    /* $t7 = 0 */
    movq $0, %r10
    movq %r10, -56(%rbp)
    /* $t8 = $in0 == $t7 */
    movq $0, %r10
    movq $1, %rax
    movq -8(%rbp), %r11
    cmp -56(%rbp), %r11
    cmove %rax, %r10
    movq %r10, -64(%rbp)
    /* $t6 = $t8 */
    movq -64(%rbp), %r10
    movq %r10, -72(%rbp)
    /* jump $t6 */
    movq -72(%rbp), %r10
    cmp $1, %r10
    je L1
L2:
    /* Nop */
    /* jump $t6 */
    movq -72(%rbp), %r10
    cmp $1, %r10
    je L3
    /* Nop */
    /* Nop */
    /* Nop */
    /* Nop */
    /* $t13 = 2 */
    movq $2, %r10
    movq %r10, -80(%rbp)
    /* $t14 = $in0 / $t13 */
    movq $0, %rdx
    movq -8(%rbp), %rax
    cqto
    idivq -80(%rbp)
    movq %rax, -88(%rbp)
    /* $t15 = 2 */
    movq $2, %r10
    movq %r10, -96(%rbp)
    /* $t16 = $t14 * $t15 */
    movq -88(%rbp), %r10
    imulq -96(%rbp), %r10
    movq %r10, -104(%rbp)
    /* $t17 = $in0 - $t16 */
    movq -8(%rbp), %r10
    subq -104(%rbp), %r10
    movq %r10, -112(%rbp)
    /* $a11 = $t17 */
    movq -112(%rbp), %r10
    movq %r10, -120(%rbp)
    /* Nop */
    /* Nop */
    /* $t18 = 2 */
    movq $2, %r10
    movq %r10, -128(%rbp)
    /* $t19 = $in21 / $t18 */
    movq $0, %rdx
    movq -16(%rbp), %rax
    cqto
    idivq -128(%rbp)
    movq %rax, -136(%rbp)
    /* $t20 = 2 */
    movq $2, %r10
    movq %r10, -144(%rbp)
    /* $t21 = $t19 * $t20 */
    movq -136(%rbp), %r10
    imulq -144(%rbp), %r10
    movq %r10, -152(%rbp)
    /* $t22 = $in21 - $t21 */
    movq -16(%rbp), %r10
    subq -152(%rbp), %r10
    movq %r10, -160(%rbp)
    /* $b12 = $t22 */
    movq -160(%rbp), %r10
    movq %r10, -168(%rbp)
    /* Nop */
    /* $t24 = 1 */
    movq $1, %r10
    movq %r10, -176(%rbp)
    /* $t25 = $a11 == $t24 */
    movq $0, %r10
    movq $1, %rax
    movq -120(%rbp), %r11
    cmp -176(%rbp), %r11
    cmove %rax, %r10
    movq %r10, -184(%rbp)
    /* $t23 = $t25 */
    movq -184(%rbp), %r10
    movq %r10, -192(%rbp)
    /* jump $t23 */
    movq -192(%rbp), %r10
    cmp $1, %r10
    je L6
L7:
    /* Nop */
    /* jump $t23 */
    movq -192(%rbp), %r10
    cmp $1, %r10
    je L8
    /* Nop */
    /* Nop */
    /* $t33 = 0 */
    movq $0, %r10
    movq %r10, -200(%rbp)
    /* $t34 = $a11 == $t33 */
    movq $0, %r10
    movq $1, %rax
    movq -120(%rbp), %r11
    cmp -200(%rbp), %r11
    cmove %rax, %r10
    movq %r10, -208(%rbp)
    /* $t32 = $t34 */
    movq -208(%rbp), %r10
    movq %r10, -216(%rbp)
    /* jump $t32 */
    movq -216(%rbp), %r10
    cmp $1, %r10
    je L10
L11:
    /* Nop */
    /* jump $t32 */
    movq -216(%rbp), %r10
    cmp $1, %r10
    je L12
    /* Nop */
    /* Nop */
    /* $t41 = 2 */
    movq $2, %r10
    movq %r10, -224(%rbp)
    /* $t42 = $tmp2 * $t41 */
    movq -32(%rbp), %r10
    imulq -224(%rbp), %r10
    movq %r10, -232(%rbp)
    /* $tmp2 = $t42 */
    movq -232(%rbp), %r10
    movq %r10, -32(%rbp)
L14:
    /* Nop */
L13:
    /* Nop */
    /* Nop */
    /* $t43 = 2 */
    movq $2, %r10
    movq %r10, -240(%rbp)
    /* $t44 = $in0 / $t43 */
    movq $0, %rdx
    movq -8(%rbp), %rax
    cqto
    idivq -240(%rbp)
    movq %rax, -248(%rbp)
    /* $in0 = $t44 */
    movq -248(%rbp), %r10
    movq %r10, -8(%rbp)
    /* Nop */
    /* $t45 = 2 */
    movq $2, %r10
    movq %r10, -256(%rbp)
    /* $t46 = $in21 / $t45 */
    movq $0, %rdx
    movq -16(%rbp), %rax
    cqto
    idivq -256(%rbp)
    movq %rax, -264(%rbp)
    /* $in21 = $t46 */
    movq -264(%rbp), %r10
    movq %r10, -16(%rbp)
    /* Nop */
    /* $t47 = 1 */
    movq $1, %r10
    movq %r10, -272(%rbp)
    /* $t48 = $count4 + $t47 */
    movq -48(%rbp), %r10
    addq -272(%rbp), %r10
    movq %r10, -280(%rbp)
    /* $count4 = $t48 */
    movq -280(%rbp), %r10
    movq %r10, -48(%rbp)
    /* Nop */
    jmp L9
L12:
    /* Nop */
    /* Nop */
    /* Nop */
    /* $t37 = 2 */
    movq $2, %r10
    movq %r10, -288(%rbp)
    /* $t38 = $tmp2 * $t37 */
    movq -32(%rbp), %r10
    imulq -288(%rbp), %r10
    movq %r10, -296(%rbp)
    /* $t39 = 1 */
    movq $1, %r10
    movq %r10, -304(%rbp)
    /* $t40 = $t38 + $t39 */
    movq -296(%rbp), %r10
    addq -304(%rbp), %r10
    movq %r10, -312(%rbp)
    /* $tmp2 = $t40 */
    movq -312(%rbp), %r10
    movq %r10, -32(%rbp)
    jmp L14
L10:
    /* Nop */
    /* Nop */
    /* $t35 = 1 */
    movq $1, %r10
    movq %r10, -320(%rbp)
    /* $t36 = $b12 == $t35 */
    movq $0, %r10
    movq $1, %rax
    movq -168(%rbp), %r11
    cmp -320(%rbp), %r11
    cmove %rax, %r10
    movq %r10, -328(%rbp)
    /* $t32 = $t36 */
    movq -328(%rbp), %r10
    movq %r10, -216(%rbp)
    jmp L11
L8:
    /* Nop */
    /* Nop */
    /* Nop */
    /* $t28 = 2 */
    movq $2, %r10
    movq %r10, -336(%rbp)
    /* $t29 = $tmp2 * $t28 */
    movq -32(%rbp), %r10
    imulq -336(%rbp), %r10
    movq %r10, -344(%rbp)
    /* $t30 = 1 */
    movq $1, %r10
    movq %r10, -352(%rbp)
    /* $t31 = $t29 + $t30 */
    movq -344(%rbp), %r10
    addq -352(%rbp), %r10
    movq %r10, -360(%rbp)
    /* $tmp2 = $t31 */
    movq -360(%rbp), %r10
    movq %r10, -32(%rbp)
    jmp L13
L6:
    /* Nop */
    /* Nop */
    /* $t26 = 0 */
    movq $0, %r10
    movq %r10, -368(%rbp)
    /* $t27 = $b12 == $t26 */
    movq $0, %r10
    movq $1, %rax
    movq -168(%rbp), %r11
    cmp -368(%rbp), %r11
    cmove %rax, %r10
    movq %r10, -376(%rbp)
    /* $t23 = $t27 */
    movq -376(%rbp), %r10
    movq %r10, -192(%rbp)
    jmp L7
L3:
    /* Nop */
    /* Nop */
    /* Nop */
    /* $t50 = 0 */
    movq $0, %r10
    movq %r10, -384(%rbp)
    /* $out49 = $t50 */
    movq -384(%rbp), %r10
    movq %r10, -392(%rbp)
    /* Nop */
L5:
    /* Nop */
    /* Nop */
    /* $t63 = 0 */
    movq $0, %r10
    movq %r10, -400(%rbp)
    /* $t64 = $count4 != $t63 */
    movq $0, %r10
    movq $1, %rax
    movq -48(%rbp), %r11
    cmp -400(%rbp), %r11
    cmovne %rax, %r10
    movq %r10, -408(%rbp)
    /* jump $t64 */
    movq -408(%rbp), %r10
    cmp $1, %r10
    je L4
    /* Nop */
    /* Nop */
    /* return $out49 */
    movq -392(%rbp), %rax
    leave
    ret
    leave
    ret
L4:
    /* Nop */
    /* Nop */
    /* $t53 = 2 */
    movq $2, %r10
    movq %r10, -416(%rbp)
    /* $t54 = $out49 * $t53 */
    movq -392(%rbp), %r10
    imulq -416(%rbp), %r10
    movq %r10, -424(%rbp)
    /* Nop */
    /* Nop */
    /* $t55 = 2 */
    movq $2, %r10
    movq %r10, -432(%rbp)
    /* $t56 = $tmp2 / $t55 */
    movq $0, %rdx
    movq -32(%rbp), %rax
    cqto
    idivq -432(%rbp)
    movq %rax, -440(%rbp)
    /* $t57 = 2 */
    movq $2, %r10
    movq %r10, -448(%rbp)
    /* $t58 = $t56 * $t57 */
    movq -440(%rbp), %r10
    imulq -448(%rbp), %r10
    movq %r10, -456(%rbp)
    /* $t59 = $tmp2 - $t58 */
    movq -32(%rbp), %r10
    subq -456(%rbp), %r10
    movq %r10, -464(%rbp)
    /* $t60 = $t54 + $t59 */
    movq -424(%rbp), %r10
    addq -464(%rbp), %r10
    movq %r10, -472(%rbp)
    /* $out49 = $t60 */
    movq -472(%rbp), %r10
    movq %r10, -392(%rbp)
    /* Nop */
    /* $t61 = 2 */
    movq $2, %r10
    movq %r10, -480(%rbp)
    /* $t62 = $tmp2 / $t61 */
    movq $0, %rdx
    movq -32(%rbp), %rax
    cqto
    idivq -480(%rbp)
    movq %rax, -488(%rbp)
    /* $tmp2 = $t62 */
    movq -488(%rbp), %r10
    movq %r10, -32(%rbp)
    /* Nop */
    /* $t51 = 1 */
    movq $1, %r10
    movq %r10, -496(%rbp)
    /* $t52 = $count4 - $t51 */
    movq -48(%rbp), %r10
    subq -496(%rbp), %r10
    movq %r10, -504(%rbp)
    /* $count4 = $t52 */
    movq -504(%rbp), %r10
    movq %r10, -48(%rbp)
    jmp L5
L1:
    /* Nop */
    /* Nop */
    /* $t9 = 0 */
    movq $0, %r10
    movq %r10, -512(%rbp)
    /* $t10 = $in21 == $t9 */
    movq $0, %r10
    movq $1, %rax
    movq -16(%rbp), %r11
    cmp -512(%rbp), %r11
    cmove %rax, %r10
    movq %r10, -520(%rbp)
    /* $t6 = $t10 */
    movq -520(%rbp), %r10
    movq %r10, -72(%rbp)
    jmp L2
    .globl main
main:
    enter $(8 * 12), $0
    /* Nop */
    /* $t1 = 0 */
    movq $0, %r10
    movq %r10, -8(%rbp)
    /* $i0 = $t1 */
    movq -8(%rbp), %r10
    movq %r10, -16(%rbp)
L16:
    /* Nop */
    /* Nop */
    /* $t9 = 40 */
    movq $40, %r10
    movq %r10, -24(%rbp)
    /* $t10 = $i0 < $t9 */
    movq $0, %r10
    movq $1, %rax
    movq -16(%rbp), %r11
    cmp -24(%rbp), %r11
    cmovl %rax, %r10
    movq %r10, -32(%rbp)
    /* jump $t10 */
    movq -32(%rbp), %r10
    cmp $1, %r10
    je L15
    /* Nop */
    leave
    ret
L15:
    /* Nop */
    /* Nop */
    /* $t5 = call Symbol(readChar:func(TypeList()):int) () */
    call readChar
    movq %rax, -40(%rbp)
    /* $tmp4 = $t5 */
    movq -40(%rbp), %r10
    movq %r10, -48(%rbp)
    /* Nop */
    /* Nop */
    /* Nop */
    /* $t6 = 7 */
    movq $7, %r10
    movq %r10, -56(%rbp)
    /* Nop */
    /* $t7 = $t6 + $i0 */
    movq -56(%rbp), %r10
    addq -16(%rbp), %r10
    movq %r10, -64(%rbp)
    /* $t8 = call Symbol(garble:func(TypeList(int, int)):int) ($tmp4$t7) */
    movq -64(%rbp), %rsi
    movq -48(%rbp), %rdi
    call garble
    movq %rax, -72(%rbp)
    /* call Symbol(printChar:func(TypeList(int)):void) ($t8) */
    movq -72(%rbp), %rdi
    call printChar
    /* Nop */
    /* $t2 = 1 */
    movq $1, %r10
    movq %r10, -80(%rbp)
    /* $t3 = $i0 + $t2 */
    movq -16(%rbp), %r10
    addq -80(%rbp), %r10
    movq %r10, -88(%rbp)
    /* $i0 = $t3 */
    movq -88(%rbp), %r10
    movq %r10, -16(%rbp)
    jmp L16
